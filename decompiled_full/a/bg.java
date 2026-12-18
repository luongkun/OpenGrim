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
import java.util.Iterator;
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
import org.jspecify.annotations.Nullable;

public class bg<T> extends AY {
   private static final String n;
   private static final String D;
   private static final String P;
   private final List<CJ0<T>> Q;
   private final List<CJ0<T>> o;
   private double S;
   private double s;
   private double H;
   private String j;
   private N9 I;
   private static String[] v;
   private static final long a = odd.CD(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map i = new HashMap(13);
   private static final long[] p;
   private static final ConcurrentMap q;
   private static final Map t;
   private static final Object[] A = new Object[13];
   private static final String[] B = new String[13];

   public bg(xr param1, N9 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bg.a J
      // 03: ldc2_w 62040818275726
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 1
      // 0a: aload 2
      // 0b: invokespecial a/AY.<init> (La/xr;La/N9;)V
      // 0e: aload 0
      // 0f: new java/util/ArrayList
      // 12: dup
      // 13: invokespecial java/util/ArrayList.<init> ()V
      // 16: putfield a/bg.Q Ljava/util/List;
      // 19: aload 0
      // 1a: aload 0
      // 1b: getfield a/bg.Q Ljava/util/List;
      // 1e: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
      // 21: putfield a/bg.o Ljava/util/List;
      // 24: aload 0
      // 25: dconst_1
      // 26: putfield a/bg.s D
      // 29: ldc2_w 7742081836581099746
      // 2c: lload 3
      // 2d: invokedynamic y (JJ)[Ljava/lang/String; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: aload 0
      // 33: ldc ""
      // 35: putfield a/bg.j Ljava/lang/String;
      // 38: astore 5
      // 3a: aload 0
      // 3b: bipush 5
      // 3c: newarray 10
      // 3e: dup
      // 3f: bipush 0
      // 40: sipush 3490
      // 43: ldc2_w 3185247875655423391
      // 46: lload 3
      // 47: lxor
      // 48: invokedynamic t (IJ)I bsm=a/bg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: iastore
      // 4e: dup
      // 4f: bipush 1
      // 50: sipush 8384
      // 53: ldc2_w 37521858021587196
      // 56: lload 3
      // 57: lxor
      // 58: invokedynamic t (IJ)I bsm=a/bg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: iastore
      // 5e: dup
      // 5f: bipush 2
      // 60: sipush 25017
      // 63: ldc2_w 5474604403572750727
      // 66: lload 3
      // 67: lxor
      // 68: invokedynamic t (IJ)I bsm=a/bg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: iastore
      // 6e: dup
      // 6f: bipush 3
      // 70: sipush 9636
      // 73: ldc2_w 5292057597124607391
      // 76: lload 3
      // 77: lxor
      // 78: invokedynamic t (IJ)I bsm=a/bg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: iastore
      // 7e: dup
      // 7f: bipush 4
      // 80: sipush 1337
      // 83: ldc2_w 7731209859694976262
      // 86: lload 3
      // 87: lxor
      // 88: invokedynamic t (IJ)I bsm=a/bg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: iastore
      // 8e: invokestatic a/N9.N ([I)La/N9;
      // 91: putfield a/bg.I La/N9;
      // 94: aload 5
      // 96: ifnull ca
      // 99: ldc2_w 7741991542752480860
      // 9c: lload 3
      // 9d: invokedynamic y (JJ)Z bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: ifeq c0
      // a5: goto b2
      // a8: ldc2_w 7742119009318940721
      // ab: lload 3
      // ac: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: bipush 0
      // b3: goto c1
      // b6: ldc2_w 7742119009318940721
      // b9: lload 3
      // ba: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: bipush 1
      // c1: ldc2_w 7742215976325897342
      // c4: lload 3
      // c5: invokedynamic y (ZJJ)V bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: return
      // try (28 -> 79): 80 a/Pl
      // try (75 -> 86): 86 a/Pl
   }

   public bg<T> F(double var1, double var3, double var5) {
      this.S = var1;
      this.s = var3;
      this.H = var5;
      return this;
   }

   public bg<T> O(String var1) {
      long var2 = a ^ 134504864258653L;
      String[] var4 = f<"y">(-6583659775469070543L, var2);

      bg var10000;
      String var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 != null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw f<"y">(var5, -6583477595507392542L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = "";
      }

      var10000.j = var10001;
      return this;
   }

   public bg<T> M(N9 var1) {
      this.I = var1;
      return this;
   }

   public bg<T> N(N9 var1, T var2, boolean var3, double var4, double var6) {
      long var8 = a ^ 119019444161156L;
      f<"y">(-830014475654133784L, var8);
      bJ var11 = new bJ(this.I).E(this.S).S(this.s).O(this.H).E(this.j).h(Math.min(var4, var6), Math.max(var4, var6));
      bJ var10000 = var11;
      bg var12 = this;

      try {
         var10000.Z(() -> var12.c());
         this.Q.add(new CJ0<>(var1, (T)var2, var3, var11));
         if (!f<"y">(-829999233145204394L, var8)) {
            f<"y">(new String[2], -830265954330707407L, var8);
         }

         return this;
      } catch (Pl var13) {
         throw f<"y">(var13, -829827356614021317L, var8);
      }
   }

   public List<CJ0<T>> z() {
      return this.o;
   }

   public double F() {
      return this.s;
   }

   public boolean v(CJ0<?> param1, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bg.a J
      // 03: ldc2_w 185662048231
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 4114141815590275723
      // 0c: lload 4
      // 0e: invokedynamic y (JJ)[Ljava/lang/String; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 1
      // 14: invokevirtual a/CJ0.Y ()La/D0;
      // 17: astore 7
      // 19: astore 6
      // 1b: aload 1
      // 1c: invokevirtual a/CJ0.a ()Z
      // 1f: aload 6
      // 21: ifnonnull 4a
      // 24: ifeq b9
      // 27: goto 35
      // 2a: ldc2_w 4114232315184177752
      // 2d: lload 4
      // 2f: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: dload 2
      // 36: aload 7
      // 38: invokevirtual a/D0.qv ()D
      // 3b: dcmpl
      // 3c: goto 4a
      // 3f: ldc2_w 4114232315184177752
      // 42: lload 4
      // 44: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 6
      // 4c: ifnonnull 74
      // 4f: iflt b9
      // 52: goto 60
      // 55: ldc2_w 4114232315184177752
      // 58: lload 4
      // 5a: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: aload 7
      // 63: invokevirtual a/bg.r (La/D0;)Z
      // 66: goto 74
      // 69: ldc2_w 4114232315184177752
      // 6c: lload 4
      // 6e: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 6
      // 76: ifnonnull b6
      // 79: ifne b5
      // 7c: goto 8a
      // 7f: ldc2_w 4114232315184177752
      // 82: lload 4
      // 84: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: dload 2
      // 8b: aload 7
      // 8d: invokevirtual a/D0.q2 ()D
      // 90: dcmpg
      // 91: aload 6
      // 93: ifnonnull b6
      // 96: goto a4
      // 99: ldc2_w 4114232315184177752
      // 9c: lload 4
      // 9e: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: ifgt b9
      // a7: goto b5
      // aa: ldc2_w 4114232315184177752
      // ad: lload 4
      // af: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: bipush 1
      // b6: goto ba
      // b9: bipush 0
      // ba: ireturn
      // try (11 -> 16): 17 a/Pl
      // try (15 -> 25): 26 a/Pl
      // try (30 -> 33): 34 a/Pl
      // try (32 -> 41): 42 a/Pl
      // try (46 -> 49): 50 a/Pl
      // try (48 -> 60): 61 a/Pl
      // try (54 -> 66): 67 a/Pl
   }

   public boolean r(D0 var1) {
      long var2 = a ^ 117030002376911L;
      String[] var4 = f<"y">(9092825320754285987L, var2);

      try {
         double var6;
         int var10000 = (var6 = var1.q2() - this.s) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
         if (var4 != null) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var5) {
         throw f<"y">(var5, 9093007500178236784L, var2);
      }

      return false;
   }

   public boolean b(D0 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bg.a J
      // 03: ldc2_w 62182867865496
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3559926774026781428
      // 0b: lload 2
      // 0c: invokedynamic y (JJ)[Ljava/lang/String; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: invokevirtual a/D0.qv ()D
      // 17: aload 0
      // 18: getfield a/bg.S D
      // 1b: dcmpg
      // 1c: aload 4
      // 1e: ifnonnull 43
      // 21: ifgt 5c
      // 24: goto 31
      // 27: ldc2_w 3559964505652750887
      // 2a: lload 2
      // 2b: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 1
      // 33: invokevirtual a/bg.r (La/D0;)Z
      // 36: goto 43
      // 39: ldc2_w 3559964505652750887
      // 3c: lload 2
      // 3d: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 4
      // 45: ifnonnull 59
      // 48: ifeq 5c
      // 4b: goto 58
      // 4e: ldc2_w 3559964505652750887
      // 51: lload 2
      // 52: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: bipush 1
      // 59: goto 5d
      // 5c: bipush 0
      // 5d: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (15 -> 24): 25 a/Pl
      // try (29 -> 32): 33 a/Pl
   }

   public void T(CJ0<?> param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bg.a J
      // 03: ldc2_w 29518946682782
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -477024370320995598
      // 0b: lload 3
      // 0c: invokedynamic y (JJ)[Ljava/lang/String; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/bg.Q Ljava/util/List;
      // 15: aload 1
      // 16: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
      // 1b: istore 6
      // 1d: astore 5
      // 1f: iload 6
      // 21: aload 5
      // 23: ifnonnull 48
      // 26: ifge 37
      // 29: goto 36
      // 2c: ldc2_w -476912559635914207
      // 2f: lload 3
      // 30: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: iload 2
      // 38: i2l
      // 39: bipush 0
      // 3a: aload 0
      // 3b: getfield a/bg.Q Ljava/util/List;
      // 3e: invokeinterface java/util/List.size ()I 1
      // 43: bipush 1
      // 44: isub
      // 45: invokestatic java/lang/Math.clamp (JII)I
      // 48: istore 7
      // 4a: aload 5
      // 4c: ifnonnull 8b
      // 4f: iload 7
      // 51: iload 6
      // 53: if_icmpne 6e
      // 56: goto 63
      // 59: ldc2_w -476912559635914207
      // 5c: lload 3
      // 5d: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: return
      // 64: ldc2_w -476912559635914207
      // 67: lload 3
      // 68: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/bg.Q Ljava/util/List;
      // 72: iload 7
      // 74: aload 0
      // 75: getfield a/bg.Q Ljava/util/List;
      // 78: iload 6
      // 7a: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 7f: checkcast a/CJ0
      // 82: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 87: aload 0
      // 88: invokevirtual a/bg.c ()V
      // 8b: return
      // try (13 -> 17): 18 a/Pl
      // try (33 -> 38): 39 a/Pl
      // try (35 -> 44): 44 a/Pl
   }

   public void n(CJ0<?> param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bg.a J
      // 03: ldc2_w 94469084185092
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4829253052291592344
      // 0b: lload 3
      // 0c: invokedynamic y (JJ)[Ljava/lang/String; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: getfield a/bg.Q Ljava/util/List;
      // 17: aload 1
      // 18: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1d: aload 5
      // 1f: ifnonnull 55
      // 22: ifeq 7b
      // 25: goto 32
      // 28: ldc2_w -4829013569547081797
      // 2b: lload 3
      // 2c: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 1
      // 33: aload 5
      // 35: ifnonnull 67
      // 38: goto 45
      // 3b: ldc2_w -4829013569547081797
      // 3e: lload 3
      // 3f: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: invokevirtual a/CJ0.a ()Z
      // 48: goto 55
      // 4b: ldc2_w -4829013569547081797
      // 4e: lload 3
      // 4f: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: iload 2
      // 56: if_icmpeq 7b
      // 59: aload 1
      // 5a: goto 67
      // 5d: ldc2_w -4829013569547081797
      // 60: lload 3
      // 61: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: iload 2
      // 68: bipush 1
      // 69: anewarray 224
      // 6c: dup_x1
      // 6d: swap
      // 6e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 71: bipush 0
      // 72: swap
      // 73: aastore
      // 74: invokevirtual a/CJ0.F ([Ljava/lang/Object;)V
      // 77: aload 0
      // 78: invokevirtual a/bg.c ()V
      // 7b: return
      // try (8 -> 15): 16 a/Pl
      // try (14 -> 23): 24 a/Pl
      // try (20 -> 29): 30 a/Pl
      // try (34 -> 37): 38 a/Pl
   }

   public void W(CJ0<?> var1, double var2, double var4) {
      try {
         if (this.Q.contains(var1)) {
            Object[] var10004 = new Object[]{null, var4};
            var10004[0] = var2;
            var1.h(var10004);
         }
      } catch (Pl var6) {
         throw b(var6);
      }
   }

   @Override
   protected CJQ j() {
      long var1 = a ^ 111622788892400L;
      String[] var10000 = f<"y">(8651198834693278620L, var1);
      CJG var4 = new CJG();
      String[] var3 = var10000;
      Iterator var5 = this.Q.iterator();

      while (true) {
         if (var5.hasNext()) {
            CJ0 var6 = (CJ0)var5.next();
            C0E var7 = new C0E();

            try {
               var7.R(b<"r">(19744, 753664496667659252L ^ var1), var6.a());
               var7.z(b<"r">(24868, 1569006235336222707L ^ var1), var6.a());
               var7.w(b<"r">(26381, 6928336524359475672L ^ var1), var6.Y().d());
               var9 = var4;
               if (var3 != null) {
                  break;
               }

               var4.e(var7);
               if (var3 == null) {
                  continue;
               }
            } catch (Pl var8) {
               throw f<"y">(var8, 8651368498984919887L, var1);
            }
         }

         var9 = var4;
         break;
      }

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
      // 000: getstatic a/bg.a J
      // 003: ldc2_w 121367596028047
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 118604645762815
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -1265458280042979869
      // 014: lload 2
      // 015: invokedynamic y (JJ)[Ljava/lang/String; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 1
      // 01d: invokevirtual a/CJQ.G ()Z
      // 020: ifne 02e
      // 023: return
      // 024: ldc2_w -1265267166549330640
      // 027: lload 2
      // 028: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: new java/util/ArrayList
      // 031: dup
      // 032: aload 0
      // 033: getfield a/bg.Q Ljava/util/List;
      // 036: invokeinterface java/util/List.size ()I 1
      // 03b: invokespecial java/util/ArrayList.<init> (I)V
      // 03e: astore 7
      // 040: aload 1
      // 041: invokevirtual a/CJQ.n ()La/CJG;
      // 044: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 047: astore 8
      // 049: aload 8
      // 04b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 050: ifeq 1af
      // 053: aload 8
      // 055: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05a: checkcast a/CJQ
      // 05d: astore 9
      // 05f: aload 6
      // 061: ifnonnull 1ba
      // 064: aload 9
      // 066: aload 6
      // 068: ifnonnull 09f
      // 06b: goto 078
      // 06e: ldc2_w -1265267166549330640
      // 071: lload 2
      // 072: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: invokevirtual a/CJQ.p ()Z
      // 07b: ifne 09d
      // 07e: goto 08b
      // 081: ldc2_w -1265267166549330640
      // 084: lload 2
      // 085: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 6
      // 08d: ifnull 049
      // 090: goto 09d
      // 093: ldc2_w -1265267166549330640
      // 096: lload 2
      // 097: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 9
      // 09f: invokevirtual a/CJQ.e ()La/C0E;
      // 0a2: astore 10
      // 0a4: aload 0
      // 0a5: aload 10
      // 0a7: sipush 19744
      // 0aa: ldc2_w 753656100471938443
      // 0ad: lload 2
      // 0ae: lxor
      // 0af: invokedynamic r (IJ)Ljava/lang/String; bsm=a/bg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc ""
      // 0b6: invokestatic a/kd.q (La/C0E;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 0b9: lload 4
      // 0bb: bipush 2
      // 0bc: anewarray 224
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 1
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: invokevirtual a/bg.n ([Ljava/lang/Object;)La/CJ0;
      // 0d0: astore 11
      // 0d2: aload 11
      // 0d4: ifnull 049
      // 0d7: aload 7
      // 0d9: aload 11
      // 0db: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 0e0: ifeq 0f5
      // 0e3: aload 6
      // 0e5: ifnull 049
      // 0e8: goto 0f5
      // 0eb: ldc2_w -1265267166549330640
      // 0ee: lload 2
      // 0ef: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 11
      // 0f7: aload 10
      // 0f9: sipush 24868
      // 0fc: ldc2_w 1568995656222781836
      // 0ff: lload 2
      // 100: lxor
      // 101: invokedynamic r (IJ)Ljava/lang/String; bsm=a/bg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 11
      // 108: invokevirtual a/CJ0.a ()Z
      // 10b: invokestatic a/kd.y (La/C0E;Ljava/lang/String;Z)Z
      // 10e: bipush 1
      // 10f: anewarray 224
      // 112: dup_x1
      // 113: swap
      // 114: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: invokevirtual a/CJ0.F ([Ljava/lang/Object;)V
      // 11d: aload 6
      // 11f: aload 10
      // 121: sipush 26381
      // 124: ldc2_w 6928346827369691047
      // 127: lload 2
      // 128: lxor
      // 129: invokedynamic r (IJ)Ljava/lang/String; bsm=a/bg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 131: astore 12
      // 133: ifnonnull 1aa
      // 136: aload 12
      // 138: ifnull 1a0
      // 13b: goto 148
      // 13e: ldc2_w -1265267166549330640
      // 141: lload 2
      // 142: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: aload 12
      // 14a: invokevirtual a/CJQ.p ()Z
      // 14d: aload 6
      // 14f: ifnonnull 1a9
      // 152: goto 15f
      // 155: ldc2_w -1265267166549330640
      // 158: lload 2
      // 159: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: ifeq 1a0
      // 162: goto 16f
      // 165: ldc2_w -1265267166549330640
      // 168: lload 2
      // 169: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: aload 11
      // 171: invokevirtual a/CJ0.Y ()La/D0;
      // 174: aload 12
      // 176: invokevirtual a/D0.A (La/CJQ;)La/D0;
      // 179: astore 13
      // 17b: aload 11
      // 17d: aload 13
      // 17f: invokevirtual a/D0.qv ()D
      // 182: aload 13
      // 184: invokevirtual a/D0.q2 ()D
      // 187: bipush 2
      // 188: anewarray 224
      // 18b: dup_x2
      // 18c: dup_x2
      // 18d: pop
      // 18e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 191: bipush 1
      // 192: swap
      // 193: aastore
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: invokevirtual a/CJ0.h ([Ljava/lang/Object;)V
      // 1a0: aload 7
      // 1a2: aload 11
      // 1a4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1a9: pop
      // 1aa: aload 6
      // 1ac: ifnull 049
      // 1af: aload 0
      // 1b0: getfield a/bg.Q Ljava/util/List;
      // 1b3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1b8: astore 8
      // 1ba: aload 8
      // 1bc: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1c1: ifeq 225
      // 1c4: aload 8
      // 1c6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1cb: checkcast a/CJ0
      // 1ce: astore 9
      // 1d0: aload 6
      // 1d2: ifnonnull 216
      // 1d5: aload 6
      // 1d7: ifnonnull 23e
      // 1da: goto 1e7
      // 1dd: ldc2_w -1265267166549330640
      // 1e0: lload 2
      // 1e1: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: aload 7
      // 1e9: aload 9
      // 1eb: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1f0: ifne 220
      // 1f3: goto 200
      // 1f6: ldc2_w -1265267166549330640
      // 1f9: lload 2
      // 1fa: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: athrow
      // 200: aload 9
      // 202: bipush 0
      // 203: anewarray 224
      // 206: invokevirtual a/CJ0.i ([Ljava/lang/Object;)V
      // 209: goto 216
      // 20c: ldc2_w -1265267166549330640
      // 20f: lload 2
      // 210: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: athrow
      // 216: aload 7
      // 218: aload 9
      // 21a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 21f: pop
      // 220: aload 6
      // 222: ifnull 1ba
      // 225: aload 0
      // 226: getfield a/bg.Q Ljava/util/List;
      // 229: invokeinterface java/util/List.clear ()V 1
      // 22e: aload 0
      // 22f: getfield a/bg.Q Ljava/util/List;
      // 232: aload 7
      // 234: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 239: pop
      // 23a: aload 0
      // 23b: invokevirtual a/bg.c ()V
      // 23e: return
      // try (14 -> 18): 18 a/Pl
      // try (40 -> 45): 46 a/Pl
      // try (42 -> 52): 53 a/Pl
      // try (50 -> 59): 60 a/Pl
      // try (95 -> 101): 102 a/Pl
      // try (134 -> 137): 138 a/Pl
      // try (135 -> 146): 147 a/Pl
      // try (142 -> 152): 153 a/Pl
      // try (201 -> 205): 206 a/Pl
      // try (203 -> 214): 215 a/Pl
      // try (210 -> 223): 224 a/Pl
   }

   private @Nullable CJ0 n(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/bg.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6229152756672275937
      // 15: lload 2
      // 16: invokedynamic y (JJ)[Ljava/lang/String; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/bg.Q Ljava/util/List;
      // 1f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 24: astore 6
      // 26: astore 5
      // 28: aload 6
      // 2a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2f: ifeq 73
      // 32: aload 6
      // 34: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 39: checkcast a/CJ0
      // 3c: astore 7
      // 3e: aload 7
      // 40: aload 5
      // 42: ifnonnull 6d
      // 45: invokevirtual a/CJ0.a ()Ljava/lang/String;
      // 48: aload 1
      // 49: bipush 0
      // 4a: aaload
      // 4b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 4e: ifeq 6e
      // 51: goto 5e
      // 54: ldc2_w 6229194327997943090
      // 57: lload 2
      // 58: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 7
      // 60: goto 6d
      // 63: ldc2_w 6229194327997943090
      // 66: lload 2
      // 67: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/bg.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: areturn
      // 6e: aload 5
      // 70: ifnull 28
      // 73: aconst_null
      // 74: areturn
      // try (27 -> 36): 37 a/Pl
      // try (30 -> 42): 43 a/Pl
   }

   public static void e(String[] var0) {
      v = var0;
   }

   public static String[] t() {
      return v;
   }

   static {
      long var20 = a ^ 58021947228131L;
      a();
      f<"y">(null, -9143128057358774442L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[6];
      int var16 = 0;
      String var15 = "¹\u0004KÚ E¼`k|¦¢ÒM¼Ö\u0010lkG\u0014Ì«\u000e©ÏRÎS\u0097\f©(\u0010^\u007f\u0099¹ØA\u0092Æµ\u0003ø\u0085\u001d{B\u008b\u0010L¬¾\u0015t¸b\u0005\u008cÍv3ÆF§¾";
      int var17 = "¹\u0004KÚ E¼`k|¦¢ÒM¼Ö\u0010lkG\u0014Ì«\u000e©ÏRÎS\u0097\f©(\u0010^\u007f\u0099¹ØA\u0092Æµ\u0003ø\u0085\u001d{B\u008b\u0010L¬¾\u0015t¸b\u0005\u008cÍv3ÆF§¾"
         .length();
      char var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     d = var18;
                     e = new ConcurrentHashMap();
                     D = b<"r">(25613, 7825284588653927373L ^ var20);
                     n = b<"r">(8543, 3573970199615807130L ^ var20);
                     P = b<"r">(1303, 628351553279048406L ^ var20);
                     t = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "B¢ \u008d:\u0087È@èðCûÐÊ`à$Ð\u0006\u009f\u0099P\u0001Ø";
                     int var5 = "B¢ \u008d:\u0087È@èðCûÐÊ`à$Ð\u0006\u009f\u0099P\u0001Ø".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    p = var6;
                                    q = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = ",?ª`v¤Ó»åJðZõ>y\u0011";
                                 var5 = ",?ª`v¤Ó»åJðZõ>y\u0011".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "\u0014(®\f¢\u001e\u0015\u0016Î\u009dhÞí$\u001cõ\u0010S\u0097ì\u001b:¨\u0017\u008a3.4¥D?èt";
                  var17 = "\u0014(®\f¢\u001e\u0015\u0016Î\u009dhÞí$\u001cõ\u0010S\u0097ì\u001b:¨\u0017\u008a3.4¥D?èt".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16090;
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
         throw new RuntimeException("a/bg", var11);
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
         throw new RuntimeException("a/bg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13132;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = q.get(var14);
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
      long var5 = p[var3];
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
      Object[] var9 = (Object[])t.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            t.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/bg", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = q.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (B[var4] != null) {
         return var4;
      }

      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 5;
         case 2 -> 44;
         case 3 -> 42;
         case 4 -> 36;
         case 5 -> 54;
         case 6 -> 1;
         case 7 -> 52;
         case 8 -> 53;
         case 9 -> 37;
         case 10 -> 0;
         case 11 -> 18;
         case 12 -> 41;
         case 13 -> 24;
         case 14 -> 38;
         case 15 -> 16;
         case 16 -> 7;
         case 17 -> 56;
         case 18 -> 45;
         case 19 -> 58;
         case 20 -> 25;
         case 21 -> 9;
         case 22 -> 4;
         case 23 -> 22;
         case 24 -> 32;
         case 25 -> 14;
         case 26 -> 2;
         case 27 -> 34;
         case 28 -> 12;
         case 29 -> 23;
         case 30 -> 13;
         case 31 -> 6;
         case 32 -> 20;
         case 33 -> 27;
         case 34 -> 62;
         case 35 -> 3;
         case 36 -> 40;
         case 37 -> 26;
         case 38 -> 31;
         case 39 -> 28;
         case 40 -> 43;
         case 41 -> 39;
         case 42 -> 57;
         case 43 -> 55;
         case 44 -> 59;
         case 45 -> 21;
         case 46 -> 19;
         case 47 -> 15;
         case 48 -> 47;
         case 49 -> 10;
         case 50 -> 51;
         case 51 -> 30;
         case 52 -> 60;
         case 53 -> 29;
         case 54 -> 49;
         case 55 -> 61;
         case 56 -> 50;
         case 57 -> 63;
         case 58 -> 11;
         case 59 -> 35;
         case 60 -> 33;
         case 61 -> 48;
         case 62 -> 17;
         default -> 46;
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

      B[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      A[0] = "h1q&";
      A[1] = "\f\u0005}}s(y%vrbg\u0004=euk.l";
      A[2] = "X\u000f4x";
      A[3] = "d\u0005m\b";
      A[4] = boolean.class;
      B[4] = "java/lang/Boolean";
      A[5] = void.class;
      B[5] = "java/lang/Void";
      A[6] = "lu\n6S]\u0019U\u00019B\u0012dM\u0012>K[\f";
      A[7] = "+A\u000e\u0000\u0014o N\u001fOua+E\u001b\u0015";
      A[8] = "\b\u0017aBN<L\u0011fX.J2M:NVmVN9C^\u0003";
      A[9] = "\u001eI\u0012}>\u0019K\u0014\u0018\u001f3yNG\u001emq\u001eH\u0017\u0003#O";
      A[10] = ")EVpJW|\u0018\\\u0012Q7|\u0014VuDZ8\u0012Fl;\u000e$\u001a^mVJ\"\nG\u0012";
      A[11] = ")=x2Gym;\u007f('>\u0013g#>_(wd 3WF/e!i\u001b!(lr&'";
      A[12] = "]d\u001f(\u0011|\b9\u0015J\r\u001c\rj\u00138^{\u000b:\u000ev` \bh@v\u0007'\u0001;\u000fJ";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = A[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(B[var4], false, bg.class.getClassLoader());
            A[var4] = var5;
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
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            A[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  A[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(527721938009024L, 0L);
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
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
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
            A[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(527721938009024L, 0L);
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
                  A[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(527721938009024L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 249 && var8 != 170 && var8 != 'q') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)A[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)A[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
