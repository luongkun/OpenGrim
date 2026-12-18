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
import java.util.LinkedHashMap;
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

public class gs {
   private final List<CJI> v;
   private final Map<String, CJI> p;
   private final Map<String, N1> l;
   private final Map<String, Integer> j;
   private static final long a = odd.cR(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[23];
   private static final String[] g = new String[23];

   public gs() {
      long var1 = a ^ 94532101809982L;
      super();
      this.v = new ArrayList<>();
      this.p = new LinkedHashMap<>(a<"s">(26156, 4215434565345605680L ^ var1));
      this.l = new LinkedHashMap<>();
      this.j = new LinkedHashMap<>(a<"s">(16623, 2128681202308636402L ^ var1));
   }

   String q(Object[] var1) {
      CEM var8 = (CEM)var1[2];
      String var3 = (String)var1[0];
      String var4 = (String)var1[3];
      QY var2 = (QY)var1[1];
      List var9 = (List)var1[4];
      long var6 = (Long)var1[6];
      HH var5 = (HH)var1[5];
      var6 = a ^ var6;
      long var10 = var6 ^ 48988561454182L;
      return b<"M">(this, new Object[]{var3, var2, var8, var10, var4, var9, var5, null}, 1238470989306022690L, var6);
   }

   String c(Object[] param1) {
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
      // 004: checkcast java/lang/String
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/CEM
      // 00e: astore 7
      // 010: dup
      // 011: bipush 7
      // 013: aaload
      // 014: checkcast java/lang/String
      // 017: astore 2
      // 018: dup
      // 019: bipush 3
      // 01a: aaload
      // 01b: checkcast java/lang/Long
      // 01e: invokevirtual java/lang/Long.longValue ()J
      // 021: lstore 4
      // 023: pop
      // 024: getstatic a/gs.a J
      // 027: lload 4
      // 029: lxor
      // 02a: lstore 4
      // 02c: ldc2_w 529111144432099847
      // 02f: lload 4
      // 031: invokedynamic L (JJ)[Ljava/lang/String; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 11
      // 038: aload 2
      // 039: aload 11
      // 03b: ifnull 0a2
      // 03e: ifnonnull 08d
      // 041: goto 04f
      // 044: ldc2_w 527208033594024307
      // 047: lload 4
      // 049: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 0
      // 050: getfield a/gs.j Ljava/util/Map;
      // 053: aload 3
      // 054: bipush 1
      // 055: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 058: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 05d: invokeinterface java/util/Map.merge (Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object; 4
      // 062: checkcast java/lang/Integer
      // 065: invokevirtual java/lang/Integer.intValue ()I
      // 068: istore 13
      // 06a: aload 11
      // 06c: aload 3
      // 06d: iload 13
      // 06f: aload 7
      // 071: ldc2_w 527048371260838981
      // 074: lload 4
      // 076: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: getstatic a/gs.b Ljava/lang/String;
      // 07e: dup_x2
      // 07f: pop
      // 080: ldc "/"
      // 082: swap
      // 083: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 088: astore 12
      // 08a: ifnonnull 0a4
      // 08d: aload 3
      // 08e: aload 2
      // 08f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001/\u0001" ]
      // 094: goto 0a2
      // 097: ldc2_w 527208033594024307
      // 09a: lload 4
      // 09c: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: astore 12
      // 0a4: new a/CJI
      // 0a7: dup
      // 0a8: aload 12
      // 0aa: aload 3
      // 0ab: aload 1
      // 0ac: bipush 1
      // 0ad: aaload
      // 0ae: checkcast a/QY
      // 0b1: aload 7
      // 0b3: aload 1
      // 0b4: bipush 4
      // 0b5: aaload
      // 0b6: checkcast java/lang/String
      // 0b9: aload 1
      // 0ba: bipush 5
      // 0bb: aaload
      // 0bc: checkcast java/util/List
      // 0bf: aload 1
      // 0c0: bipush 6
      // 0c2: aaload
      // 0c3: checkcast a/HH
      // 0c6: invokespecial a/CJI.<init> (Ljava/lang/String;Ljava/lang/String;La/ML;La/cX;Ljava/lang/String;Ljava/util/List;La/HH;)V
      // 0c9: astore 13
      // 0cb: lconst_0
      // 0cc: lload 4
      // 0ce: lcmp
      // 0cf: ifgt 0d7
      // 0d2: aload 11
      // 0d4: ifnull 11e
      // 0d7: aload 0
      // 0d8: lconst_0
      // 0d9: lload 4
      // 0db: lcmp
      // 0dc: ifge 113
      // 0df: getfield a/gs.p Ljava/util/Map;
      // 0e2: aload 12
      // 0e4: aload 13
      // 0e6: invokeinterface java/util/Map.putIfAbsent (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0eb: ifnull 112
      // 0ee: goto 0fc
      // 0f1: ldc2_w 527208033594024307
      // 0f4: lload 4
      // 0f6: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: new java/lang/IllegalArgumentException
      // 0ff: dup
      // 100: aconst_null
      // 101: pop
      // 102: aconst_null
      // 103: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 106: athrow
      // 107: ldc2_w 527208033594024307
      // 10a: lload 4
      // 10c: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 0
      // 113: getfield a/gs.v Ljava/util/List;
      // 116: aload 13
      // 118: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 11d: pop
      // 11e: aload 12
      // 120: areturn
      // try (31 -> 35): 36 java/lang/IllegalArgumentException
      // try (64 -> 68): 69 java/lang/IllegalArgumentException
      // try (101 -> 113): 114 java/lang/IllegalArgumentException
      // try (103 -> 125): 125 java/lang/IllegalArgumentException
   }

   String p(Object[] var1) {
      String var2 = (String)var1[0];
      long var5 = (Long)var1[3];
      ls var4 = (ls)var1[1];
      var5 = a ^ var5;
      String[] var10000 = b<"L">(-4223074049695702988L, var5);
      N1 var8 = new N1(
         var2,
         new b7(
            b<"M">(var4, -4223116324827447045L, var5),
            b<"M">(var4, -4223009984561305870L, var5),
            b<"M">(var4, -4223764350956321348L, var5),
            b<"M">(var4, -4223351127646787007L, var5)
         ),
         (ef)var1[2]
      );
      String[] var7 = var10000;
      N1 var9 = this.l.putIfAbsent(var2, var8);

      label25: {
         try {
            var13 = var9;
            if (var7 == null) {
               break label25;
            }

            if (var9 == null) {
               return var2;
            }
         } catch (IllegalArgumentException var11) {
            throw b<"L">(var11, -4223703930263149760L, var5);
         }

         var13 = var9;
      }

      try {
         if (!b<"M">(var13, var8, -4223394896814593935L, var5)) {
            Object var10002 = null;
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var10) {
         throw b<"L">(var10, -4223703930263149760L, var5);
      }

      return var2;
   }

   TB M(Object[] var1) {
      return new TB(this.v, this.p, this.l, (Set<Ie>)var1[0], (CFt)var1[1]);
   }

   static List j(@Nullable Object... param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast [Ljava/lang/String;
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic a/gs.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w 133092511197922
      // 01e: lxor
      // 01f: lstore 4
      // 021: pop2
      // 022: ldc2_w 7729556416390041108
      // 025: lload 2
      // 026: invokedynamic L (JJ)[Ljava/lang/String; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: bipush 0
      // 02c: istore 7
      // 02e: astore 6
      // 030: bipush 0
      // 031: istore 8
      // 033: iload 8
      // 035: aload 1
      // 036: arraylength
      // 037: if_icmpge 0f6
      // 03a: aload 1
      // 03b: iload 8
      // 03d: aaload
      // 03e: astore 9
      // 040: aload 6
      // 042: lload 2
      // 043: lconst_1
      // 044: lcmp
      // 045: iflt 0f3
      // 048: ifnull 0f1
      // 04b: aload 6
      // 04d: lload 2
      // 04e: lconst_0
      // 04f: lcmp
      // 050: ifle 129
      // 053: ifnull 128
      // 056: goto 063
      // 059: ldc2_w 7728781391479754080
      // 05c: lload 2
      // 05d: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 9
      // 065: ifnull 0ee
      // 068: goto 075
      // 06b: ldc2_w 7728781391479754080
      // 06e: lload 2
      // 06f: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 1
      // 076: iload 7
      // 078: aload 6
      // 07a: ifnull 0eb
      // 07d: goto 08a
      // 080: ldc2_w 7728781391479754080
      // 083: lload 2
      // 084: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 9
      // 08c: lload 4
      // 08e: bipush 4
      // 08f: anewarray 4
      // 092: dup_x2
      // 093: dup_x2
      // 094: pop
      // 095: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 098: bipush 3
      // 099: swap
      // 09a: aastore
      // 09b: dup_x1
      // 09c: swap
      // 09d: bipush 2
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a5: bipush 1
      // 0a6: swap
      // 0a7: aastore
      // 0a8: dup_x1
      // 0a9: swap
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w 7728999722507192669
      // 0b0: lload 2
      // 0b1: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ifeq 0d8
      // 0b9: goto 0c6
      // 0bc: ldc2_w 7728781391479754080
      // 0bf: lload 2
      // 0c0: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 6
      // 0c8: ifnonnull 0ee
      // 0cb: goto 0d8
      // 0ce: ldc2_w 7728781391479754080
      // 0d1: lload 2
      // 0d2: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 1
      // 0d9: iload 7
      // 0db: iinc 7 1
      // 0de: goto 0eb
      // 0e1: ldc2_w 7728781391479754080
      // 0e4: lload 2
      // 0e5: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 9
      // 0ed: aastore
      // 0ee: iinc 8 1
      // 0f1: aload 6
      // 0f3: ifnonnull 033
      // 0f6: lload 2
      // 0f7: lconst_1
      // 0f8: lcmp
      // 0f9: iflt 128
      // 0fc: iload 7
      // 0fe: tableswitch 63 0 2 26 42 51
      // 118: invokestatic java/util/List.of ()Ljava/util/List;
      // 11b: goto 149
      // 11e: ldc2_w 7728781391479754080
      // 121: lload 2
      // 122: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 1
      // 129: bipush 0
      // 12a: aaload
      // 12b: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 12e: goto 149
      // 131: aload 1
      // 132: bipush 0
      // 133: aaload
      // 134: aload 1
      // 135: bipush 1
      // 136: aaload
      // 137: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 13a: goto 149
      // 13d: aload 1
      // 13e: iload 7
      // 140: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 143: checkcast [Ljava/lang/String;
      // 146: invokestatic java/util/List.of ([Ljava/lang/Object;)Ljava/util/List;
      // 149: areturn
      // try (39 -> 51): 52 java/lang/IllegalArgumentException
      // try (45 -> 58): 59 java/lang/IllegalArgumentException
      // try (56 -> 67): 68 java/lang/IllegalArgumentException
      // try (63 -> 103): 104 java/lang/IllegalArgumentException
      // try (72 -> 110): 111 java/lang/IllegalArgumentException
      // try (108 -> 118): 119 java/lang/IllegalArgumentException
      // try (132 -> 136): 136 java/lang/IllegalArgumentException
   }

   private static boolean b(Object[] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast [Ljava/lang/String;
      // 1c: astore 5
      // 1e: pop
      // 1f: getstatic a/gs.a J
      // 22: lload 2
      // 23: lxor
      // 24: lstore 2
      // 25: ldc2_w -2035647460842240273
      // 28: lload 2
      // 29: invokedynamic L (JJ)[Ljava/lang/String; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: bipush 0
      // 2f: istore 7
      // 31: astore 6
      // 33: iload 7
      // 35: iload 4
      // 37: if_icmpge 7e
      // 3a: aload 5
      // 3c: iload 7
      // 3e: aaload
      // 3f: aload 0
      // 40: bipush 2
      // 41: aaload
      // 42: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 45: aload 6
      // 47: lload 2
      // 48: ldc2_w 3840407538333303781
      // 4b: lcmp
      // 4c: ifgt 54
      // 4f: ifnull 85
      // 52: aload 6
      // 54: ifnull 75
      // 57: goto 64
      // 5a: ldc2_w -2037546457034439269
      // 5d: lload 2
      // 5e: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: ifeq 76
      // 67: goto 74
      // 6a: ldc2_w -2037546457034439269
      // 6d: lload 2
      // 6e: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: bipush 1
      // 75: ireturn
      // 76: iinc 7 1
      // 79: aload 6
      // 7b: ifnonnull 33
      // 7e: lconst_0
      // 7f: lload 2
      // 80: lcmp
      // 81: ifgt 3a
      // 84: bipush 0
      // 85: ireturn
      // try (32 -> 47): 48 java/lang/IllegalArgumentException
      // try (45 -> 53): 54 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var11 = a ^ 42250562045766L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("Õ\u008c}7\u0014ïOP.\u009d\u001eî¾Z\u009e±".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      b = var19;
      e = new HashMap(13);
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
      String var4 = "²%\u0088k ïQ}z\u0017fÂ¤\u000fÊé";
      int var5 = "²%\u0088k ïQ}z\u0017fÂ¤\u000fÊé".length();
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6970;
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/gs", var15);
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
         throw new RuntimeException("a/gs" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 18;
         case 1 -> 17;
         case 2 -> 0;
         case 3 -> 31;
         case 4 -> 11;
         case 5 -> 36;
         case 6 -> 45;
         case 7 -> 54;
         case 8 -> 47;
         case 9 -> 30;
         case 10 -> 8;
         case 11 -> 3;
         case 12 -> 5;
         case 13 -> 53;
         case 14 -> 41;
         case 15 -> 15;
         case 16 -> 12;
         case 17 -> 43;
         case 18 -> 62;
         case 19 -> 28;
         case 20 -> 4;
         case 21 -> 34;
         case 22 -> 42;
         case 23 -> 35;
         case 24 -> 55;
         case 25 -> 23;
         case 26 -> 6;
         case 27 -> 2;
         case 28 -> 24;
         case 29 -> 20;
         case 30 -> 40;
         case 31 -> 50;
         case 32 -> 59;
         case 33 -> 16;
         case 34 -> 1;
         case 35 -> 13;
         case 36 -> 26;
         case 37 -> 10;
         case 38 -> 57;
         case 39 -> 60;
         case 40 -> 56;
         case 41 -> 22;
         case 42 -> 37;
         case 43 -> 44;
         case 44 -> 14;
         case 45 -> 29;
         case 46 -> 39;
         case 47 -> 48;
         case 48 -> 51;
         case 49 -> 46;
         case 50 -> 61;
         case 51 -> 9;
         case 52 -> 33;
         case 53 -> 19;
         case 54 -> 52;
         case 55 -> 7;
         case 56 -> 32;
         case 57 -> 63;
         case 58 -> 49;
         case 59 -> 38;
         case 60 -> 27;
         case 61 -> 21;
         case 62 -> 25;
         default -> 58;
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
      f[0] = "\u0016pB&)";
      f[1] = "\"5ZK\r\rW\u0015QD\u001cB*\rBC\u0015\u000bB";
      f[2] = "\u0018\u0010s]m";
      f[3] = "zN\u0011[\u0004yqA\u0000\u0014yabF\t]";
      f[4] = "w\u0017\u0010\"";
      f[5] = "Qh'5,xZg6zKxWl65nUIn$9gzOL)7gdO`>:";
      f[6] = ")KkL\n[\\k`C\u001b\u0014=ekH\u001fNI";
      f[7] = "f2aD";
      f[8] = double.class;
      g[8] = "java/lang/Double";
      f[9] = "zjS\r";
      f[10] = "/Lsb%{$Cb-Du/Hfw";
      f[11] = boolean.class;
      g[11] = "java/lang/Boolean";
      f[12] = "\u000b]]\u00133!~}V\u001c\"n\u001fs]\u0017&4k";
      f[13] = "M\\\nI$7\u000e\u0006\u0003DE\u000b7`P\\{1NY\u0014Qzlp";
      f[14] = "$:mL_O8/|+U1{m/\u0014Y\b)1-A8";
      f[15] = "ILKs\u007f\r\n\u0016B~\u001e1\u0015p\u0011f \u000bJIUk!Vt";
      f[16] = "\u007f\u001cS.fF+H\ng\u0000\u0015E\u001e\u0002.9\u0003:G\u001f,\u007f{";
      f[17] = "p:z\u0002M\u0013'(x\u00036\u001f7>+_Mrqs.WZ\u0002\u007f#y]6M5}~\n\n\u001d,y2;";
      f[18] = "o\\ ~=u,\u0006)s\\IR]5';*k\u00198&f\u0014";
      f[19] = "y5\u000b\u0005\u0012%/0\u0003\u0013})C~[\u0005@~}>V\f\u0003By#\u0003[\u0005= >\u0001\u001d}";
      f[20] = "\u0019Y({\"LZ\u0003!vC|$X=\"$\u0013\u001d\u001c0#y-";
      f[21] = "N\u0019sy/L\u0018\u001c{o@BtY<dy\u0011\u0013_xx.+O\u001c8'zLIX$p@";
      f[22] = "7'i\bl\u000ea\"a\u001e\u0003\u0003\rl9\b>U3,4\u0001}i2'fS2Ub>b\u001f\u0003";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, gs.class.getClassLoader());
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
            var12 = b(734536450171859L, 0L);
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
            var23 = b(734536450171859L, 0L);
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
            var23 = b(734536450171859L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 194 && var8 != 'P' && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("a/gs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
