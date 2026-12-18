package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class MD {
   private static final double p = 0.5;
   private final Map<cu, ls> h;
   private final Map<TD, ls> y;
   private final Map<TD, ls> N;
   private static final long a = odd.kR(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[93];
   private static final String[] d = new String[93];

   public MD() {
      long var1 = a ^ 17595409501739L;
      super();
      this.h = new IdentityHashMap<>((int)b);
      this.y = new IdentityHashMap<>((int)b);
      this.N = new IdentityHashMap<>((int)b);
   }

   public void j() {
      this.h.clear();
      this.y.clear();
      this.N.clear();
   }

   public ls h(TD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MD.a J
      // 03: ldc2_w 60441982420143
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 30009702419129
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4403266165050651557
      // 14: lload 2
      // 15: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/MD.N Ljava/util/Map;
      // 1e: aload 1
      // 1f: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 24: checkcast a/ls
      // 27: astore 7
      // 29: astore 6
      // 2b: aload 7
      // 2d: aload 6
      // 2f: ifnull 6e
      // 32: ifnull 4f
      // 35: goto 42
      // 38: ldc2_w 4404176976109605320
      // 3b: lload 2
      // 3c: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 7
      // 44: areturn
      // 45: ldc2_w 4404176976109605320
      // 48: lload 2
      // 49: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: lload 4
      // 52: aload 1
      // 53: bipush 2
      // 54: anewarray 4
      // 57: dup_x1
      // 58: swap
      // 59: bipush 1
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62: bipush 0
      // 63: swap
      // 64: aastore
      // 65: ldc2_w 4396712821181950366
      // 68: lload 2
      // 69: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: astore 8
      // 70: aload 0
      // 71: getfield a/MD.N Ljava/util/Map;
      // 74: aload 1
      // 75: aload 8
      // 77: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 7c: pop
      // 7d: aload 8
      // 7f: areturn
      // try (20 -> 24): 25 java/lang/MatchException
      // try (23 -> 31): 31 java/lang/MatchException
   }

   private ls t(Object[] param1) {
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
      // 00e: checkcast a/TD
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/MD.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 52533783999241
      // 01e: lxor
      // 01f: lstore 5
      // 021: pop2
      // 022: ldc2_w 5621255385836568764
      // 025: lload 3
      // 026: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: aload 2
      // 02d: ldc2_w 5627901668387128709
      // 030: lload 3
      // 031: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 8
      // 038: astore 7
      // 03a: aload 8
      // 03c: astore 9
      // 03e: aload 2
      // 03f: ldc2_w 5620502414768727158
      // 042: lload 3
      // 043: invokedynamic ß (Ljava/lang/Object;JJ)La/Lr; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w 5628166652749155806
      // 04b: lload 3
      // 04c: invokedynamic ß (Ljava/lang/Object;JJ)La/oI; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w 5622290949939618904
      // 054: lload 3
      // 055: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 05f: astore 10
      // 061: aload 10
      // 063: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 068: ifeq 259
      // 06b: aload 10
      // 06d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 072: checkcast a/g0
      // 075: astore 11
      // 077: aload 11
      // 079: aload 7
      // 07b: ifnull 0b0
      // 07e: ldc2_w 5622507311672057929
      // 081: lload 3
      // 082: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ifne 0a9
      // 08a: goto 097
      // 08d: ldc2_w 5622736862841594577
      // 090: lload 3
      // 091: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 7
      // 099: ifnonnull 061
      // 09c: goto 0a9
      // 09f: ldc2_w 5622736862841594577
      // 0a2: lload 3
      // 0a3: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 11
      // 0ab: dup
      // 0ac: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0af: pop
      // 0b0: astore 12
      // 0b2: bipush 0
      // 0b3: istore 13
      // 0b5: aload 12
      // 0b7: aload 7
      // 0b9: ifnull 24f
      // 0bc: iload 13
      // 0be: invokedynamic typeSwitch (La/g0;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/Vz, a/Eq, a/FF, a/gD, a/y, a/Hf, a/ib ]
      // 0c3: tableswitch 51 0 6 71 140 215 281 345 363 381
      // 0ec: ldc2_w 5622736862841594577
      // 0ef: lload 3
      // 0f0: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: new java/lang/MatchException
      // 0f9: dup
      // 0fa: aconst_null
      // 0fb: aconst_null
      // 0fc: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0ff: athrow
      // 100: ldc2_w 5622736862841594577
      // 103: lload 3
      // 104: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 12
      // 10c: checkcast a/Vz
      // 10f: astore 14
      // 111: aload 7
      // 113: lload 3
      // 114: lconst_1
      // 115: lcmp
      // 116: iflt 256
      // 119: aload 9
      // 11b: lload 5
      // 11d: aload 8
      // 11f: aload 14
      // 121: bipush 3
      // 122: anewarray 4
      // 125: dup_x1
      // 126: swap
      // 127: bipush 2
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: bipush 1
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w 5621637238543536351
      // 13b: lload 3
      // 13c: invokedynamic Ä (Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w 5621336685401480559
      // 144: lload 3
      // 145: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: astore 9
      // 14c: ifnonnull 254
      // 14f: aload 12
      // 151: checkcast a/Eq
      // 154: astore 15
      // 156: aload 7
      // 158: lconst_1
      // 159: lload 3
      // 15a: lcmp
      // 15b: ifge 256
      // 15e: aload 9
      // 160: aload 15
      // 162: ldc2_w 5628273246465101893
      // 165: lload 3
      // 166: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 15
      // 16d: ldc2_w 5628273246465101893
      // 170: lload 3
      // 171: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: aload 15
      // 178: ldc2_w 5628273246465101893
      // 17b: lload 3
      // 17c: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 15
      // 183: ldc2_w 5628273246465101893
      // 186: lload 3
      // 187: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w 5628565801837675342
      // 18f: lload 3
      // 190: invokedynamic ß (Ljava/lang/Object;DDDDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: astore 9
      // 197: ifnonnull 254
      // 19a: aload 12
      // 19c: checkcast a/FF
      // 19f: astore 16
      // 1a1: aload 7
      // 1a3: lload 3
      // 1a4: lconst_1
      // 1a5: lcmp
      // 1a6: iflt 256
      // 1a9: aload 16
      // 1ab: ldc2_w 5622365989646380240
      // 1ae: lload 3
      // 1af: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: aload 16
      // 1b6: ldc2_w 5627430051603845348
      // 1b9: lload 3
      // 1ba: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: invokestatic java/lang/Math.max (DD)D
      // 1c2: dstore 17
      // 1c4: aload 9
      // 1c6: dload 17
      // 1c8: dload 17
      // 1ca: dload 17
      // 1cc: dload 17
      // 1ce: ldc2_w 5628565801837675342
      // 1d1: lload 3
      // 1d2: invokedynamic ß (Ljava/lang/Object;DDDDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: astore 9
      // 1d9: ifnonnull 254
      // 1dc: aload 12
      // 1de: checkcast a/gD
      // 1e1: astore 17
      // 1e3: aload 7
      // 1e5: lload 3
      // 1e6: lconst_0
      // 1e7: lcmp
      // 1e8: ifle 256
      // 1eb: aload 17
      // 1ed: ldc2_w 5627573106339496515
      // 1f0: lload 3
      // 1f1: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: aload 17
      // 1f8: ldc2_w 5622007533492720430
      // 1fb: lload 3
      // 1fc: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: dadd
      // 202: dstore 18
      // 204: aload 9
      // 206: dload 18
      // 208: dload 18
      // 20a: dload 18
      // 20c: dload 18
      // 20e: ldc2_w 5628565801837675342
      // 211: lload 3
      // 212: invokedynamic ß (Ljava/lang/Object;DDDDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: astore 9
      // 219: ifnonnull 254
      // 21c: aload 12
      // 21e: checkcast a/y
      // 221: astore 18
      // 223: aload 7
      // 225: lconst_1
      // 226: lload 3
      // 227: lcmp
      // 228: ifgt 256
      // 22b: ifnonnull 254
      // 22e: aload 12
      // 230: checkcast a/Hf
      // 233: astore 19
      // 235: aload 7
      // 237: lload 3
      // 238: lconst_1
      // 239: lcmp
      // 23a: ifle 256
      // 23d: ifnonnull 254
      // 240: aload 12
      // 242: goto 24f
      // 245: ldc2_w 5622736862841594577
      // 248: lload 3
      // 249: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: athrow
      // 24f: checkcast a/ib
      // 252: astore 20
      // 254: aload 7
      // 256: ifnonnull 061
      // 259: ldc2_w -1938096425163636437
      // 25c: lload 3
      // 25d: lcmp
      // 25e: ifge 061
      // 261: aload 9
      // 263: areturn
      // try (54 -> 61): 62 java/lang/MatchException
      // try (57 -> 68): 69 java/lang/MatchException
      // try (80 -> 86): 86 java/lang/MatchException
      // try (83 -> 96): 96 java/lang/MatchException
      // try (237 -> 244): 245 java/lang/MatchException
   }

   public ls W(TD var1, Vz var2) {
      long var3 = a ^ 25805494788674L;
      long var5 = var3 ^ 53349062289149L;
      return a<"Ä">(new Object[]{var5, a<"ß">(this, var1, -2599054181940883343L, var3), var2}, -2598561546445634261L, var3);
   }

   private static ls A(Object[] var0) {
      Vz var1 = (Vz)var0[2];
      long var3 = (Long)var0[0];
      var3 = a ^ var3;
      double var5 = Math.max(0.0, a<"ß">(var1, -8884289154320486758L, var3) + a<"ß">(var1, -8887433118405970400L, var3));
      ls var7 = a<"ß">((ls)var0[1], var5, var5, var5, var5, -8884013781961635353L, var3);
      return new ls(
         a<"ß">(var7, -8886915323432468334L, var3) + a<"ß">(a<"ß">(var1, -8884251258904303466L, var3), -8887117078993989140L, var3),
         a<"ß">(var7, -8885472851859325738L, var3) + a<"ß">(a<"ß">(var1, -8884251258904303466L, var3), -8885321755427466652L, var3),
         a<"ß">(var7, -8884815635633167991L, var3) + a<"ß">(a<"ß">(var1, -8884251258904303466L, var3), -8887117078993989140L, var3),
         a<"ß">(var7, -8887061158529864035L, var3) + a<"ß">(a<"ß">(var1, -8884251258904303466L, var3), -8885321755427466652L, var3)
      );
   }

   public ls Q(TD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MD.a J
      // 03: ldc2_w 49954818108224
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 2117379610171
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 5977561660389547082
      // 14: lload 2
      // 15: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/MD.y Ljava/util/Map;
      // 1e: aload 1
      // 1f: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 24: checkcast a/ls
      // 27: astore 7
      // 29: astore 6
      // 2b: aload 7
      // 2d: aload 6
      // 2f: ifnull 6e
      // 32: ifnull 4f
      // 35: goto 42
      // 38: ldc2_w 5976800311982161447
      // 3b: lload 2
      // 3c: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 7
      // 44: areturn
      // 45: ldc2_w 5976800311982161447
      // 48: lload 2
      // 49: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: lload 4
      // 52: aload 1
      // 53: bipush 2
      // 54: anewarray 4
      // 57: dup_x1
      // 58: swap
      // 59: bipush 1
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62: bipush 0
      // 63: swap
      // 64: aastore
      // 65: ldc2_w 5976995762432784311
      // 68: lload 2
      // 69: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: astore 8
      // 70: aload 0
      // 71: getfield a/MD.y Ljava/util/Map;
      // 74: aload 1
      // 75: aload 8
      // 77: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 7c: pop
      // 7d: aload 8
      // 7f: areturn
      // try (20 -> 24): 25 java/lang/MatchException
      // try (23 -> 31): 31 java/lang/MatchException
   }

   private ls C(Object[] var1) {
      TD var2 = (TD)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 97321060071659L;
      long var7 = var3 ^ 65969054567130L;
      long var9 = var3 ^ 68963375205980L;
      long var11 = var3 ^ 113948583893604L;
      ls var14 = a<"ß">(this, new Object[]{var2, var5}, -182474015647742842L, var3);
      Object[] var10005 = new Object[]{null, null, null, 0.0};
      var10005[2] = var7;
      var10005[1] = var14;
      var10005[0] = var2;
      ls var15 = a<"Ä">(var10005, -184151594337892525L, var3);
      String[] var10000 = a<"Ä">(-184730263692905519L, var3);
      List var16 = a<"ß">(a<"ß">(a<"ß">(var2, -185483099501996261L, var3), -182885135429157197L, var3), -182666560417050302L, var3);
      String[] var13 = var10000;
      Iterator var17 = var16.iterator();

      while (true) {
         if (var17.hasNext()) {
            Ag var18 = (Ag)var17.next();
            var21 = a<"Ä">(new Object[]{var2, var14, var18, var11}, -186703965826118950L, var3);
            if (var13 == null) {
               break;
            }

            ls var19 = var21;
            Object[] var10007 = new Object[]{null, null, null, a<"Ä">(new Object[]{var14, var9, var19}, -183364319281500680L, var3)};
            var10007[2] = var7;
            var10007[1] = var19;
            var10007[0] = var2;
            var15 = a<"ß">(var15, a<"Ä">(var10007, -184151594337892525L, var3), -184648826942804478L, var3);
            if (var13 != null) {
               continue;
            }
         }

         var21 = var15;
         break;
      }

      return var21;
   }

   private ls S(Object[] param1) {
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
      // 04: checkcast a/TD
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/MD.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 8945496618281300634
      // 1c: lload 3
      // 1d: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 0
      // 23: aload 2
      // 24: ldc2_w 8946048560777005659
      // 27: lload 3
      // 28: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 6
      // 2f: astore 5
      // 31: aload 2
      // 32: aload 5
      // 34: ifnull 58
      // 37: instanceof a/re
      // 3a: ifeq 62
      // 3d: goto 4a
      // 40: ldc2_w 8944576948202230007
      // 43: lload 3
      // 44: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 2
      // 4b: goto 58
      // 4e: ldc2_w 8944576948202230007
      // 51: lload 3
      // 52: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: checkcast a/re
      // 5b: astore 7
      // 5d: aload 5
      // 5f: ifnonnull 6f
      // 62: aload 6
      // 64: areturn
      // 65: ldc2_w 8944576948202230007
      // 68: lload 3
      // 69: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 7
      // 71: ldc2_w 8944264967152315465
      // 74: lload 3
      // 75: invokedynamic ß (Ljava/lang/Object;JJ)La/CEP; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w 8946216724816667712
      // 7d: lload 3
      // 7e: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: ldc2_w 0.5
      // 86: dmul
      // 87: dstore 8
      // 89: aload 6
      // 8b: dload 8
      // 8d: dload 8
      // 8f: dload 8
      // 91: dload 8
      // 93: ldc2_w 8951699192043368808
      // 96: lload 3
      // 97: invokedynamic ß (Ljava/lang/Object;DDDDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: areturn
      // try (27 -> 32): 33 java/lang/MatchException
      // try (30 -> 38): 39 java/lang/MatchException
      // try (45 -> 49): 49 java/lang/MatchException
   }

   private static ls r(Object[] param0) {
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
      // 04: checkcast a/TD
      // 07: astore 6
      // 09: dup
      // 0a: bipush 2
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast a/ls
      // 19: astore 1
      // 1a: pop
      // 1b: getstatic a/MD.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w -3596781004075056981
      // 24: lload 2
      // 25: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 7
      // 2c: aload 6
      // 2e: aload 7
      // 30: ifnull 55
      // 33: instanceof a/e_
      // 36: ifeq 9a
      // 39: goto 46
      // 3c: ldc2_w -3598123056710851898
      // 3f: lload 2
      // 40: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 6
      // 48: goto 55
      // 4b: ldc2_w -3598123056710851898
      // 4e: lload 2
      // 4f: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: checkcast a/e_
      // 58: astore 8
      // 5a: aload 8
      // 5c: ldc2_w -3598286057369711997
      // 5f: lload 2
      // 60: invokedynamic ß (Ljava/lang/Object;JJ)La/FO; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: astore 10
      // 67: aload 10
      // 69: aload 7
      // 6b: ifnull 90
      // 6e: instanceof a/fI
      // 71: ifeq 9a
      // 74: goto 81
      // 77: ldc2_w -3598123056710851898
      // 7a: lload 2
      // 7b: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 10
      // 83: goto 90
      // 86: ldc2_w -3598123056710851898
      // 89: lload 2
      // 8a: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: checkcast a/fI
      // 93: astore 9
      // 95: aload 7
      // 97: ifnonnull a6
      // 9a: aload 1
      // 9b: areturn
      // 9c: ldc2_w -3598123056710851898
      // 9f: lload 2
      // a0: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: aload 9
      // a8: aload 0
      // a9: bipush 3
      // aa: aaload
      // ab: checkcast java/lang/Double
      // ae: invokevirtual java/lang/Double.doubleValue ()D
      // b1: ldc2_w -3599644348092642164
      // b4: lload 2
      // b5: invokedynamic ß (Ljava/lang/Object;DJJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: dstore 10
      // bc: dload 10
      // be: dconst_0
      // bf: dcmpl
      // c0: ifne d1
      // c3: aload 1
      // c4: goto e3
      // c7: ldc2_w -3598123056710851898
      // ca: lload 2
      // cb: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: aload 1
      // d2: dload 10
      // d4: dload 10
      // d6: dload 10
      // d8: dload 10
      // da: ldc2_w -3599588312215207079
      // dd: lload 2
      // de: invokedynamic ß (Ljava/lang/Object;DDDDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: areturn
      // try (26 -> 31): 32 java/lang/MatchException
      // try (29 -> 37): 38 java/lang/MatchException
      // try (49 -> 54): 55 java/lang/MatchException
      // try (52 -> 60): 61 java/lang/MatchException
      // try (67 -> 71): 71 java/lang/MatchException
      // try (85 -> 91): 91 java/lang/MatchException
   }

   private static double B(Object[] var0) {
      ls var3 = (ls)var0[0];
      ls var4 = (ls)var0[2];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      return Math.max(
         Math.max(
            a<"ß">(var3, -3849656466868973910L, var1) - a<"ß">(var4, -3849656466868973910L, var1),
            a<"ß">(var3, -3852717556940639506L, var1) - a<"ß">(var4, -3852717556940639506L, var1)
         ),
         Math.max(
            a<"ß">(var4, -3852025673487487055L, var1) - a<"ß">(var3, -3852025673487487055L, var1),
            a<"ß">(var4, -3849802828070543195L, var1) - a<"ß">(var3, -3849802828070543195L, var1)
         )
      );
   }

   private static ls y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/Ag
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/TD
      // 019: astore 1
      // 01a: pop
      // 01b: getstatic a/MD.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: ldc2_w 2210131512474865685
      // 026: lload 4
      // 028: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 0
      // 02e: bipush 1
      // 02f: aaload
      // 030: checkcast a/ls
      // 033: aload 2
      // 034: ldc2_w 2209608576256051932
      // 037: lload 4
      // 039: invokedynamic ß (Ljava/lang/Object;JJ)La/dL; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w 2212472117956008082
      // 041: lload 4
      // 043: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 7
      // 04a: astore 6
      // 04c: aload 1
      // 04d: aload 6
      // 04f: ifnull 075
      // 052: instanceof a/e_
      // 055: ifeq 0bd
      // 058: goto 066
      // 05b: ldc2_w 2210909499770188408
      // 05e: lload 4
      // 060: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 1
      // 067: goto 075
      // 06a: ldc2_w 2210909499770188408
      // 06d: lload 4
      // 06f: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: checkcast a/e_
      // 078: astore 8
      // 07a: aload 8
      // 07c: ldc2_w 2210719551294872125
      // 07f: lload 4
      // 081: invokedynamic ß (Ljava/lang/Object;JJ)La/FO; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: astore 10
      // 088: aload 10
      // 08a: aload 6
      // 08c: ifnull 0b3
      // 08f: instanceof a/gH
      // 092: ifeq 0bd
      // 095: goto 0a3
      // 098: ldc2_w 2210909499770188408
      // 09b: lload 4
      // 09d: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 10
      // 0a5: goto 0b3
      // 0a8: ldc2_w 2210909499770188408
      // 0ab: lload 4
      // 0ad: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: checkcast a/gH
      // 0b6: astore 9
      // 0b8: aload 6
      // 0ba: ifnonnull 0cb
      // 0bd: aload 7
      // 0bf: areturn
      // 0c0: ldc2_w 2210909499770188408
      // 0c3: lload 4
      // 0c5: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 9
      // 0cd: ldc2_w 2210222897291476678
      // 0d0: lload 4
      // 0d2: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 2
      // 0d8: ldc2_w 2209608576256051932
      // 0db: lload 4
      // 0dd: invokedynamic ß (Ljava/lang/Object;JJ)La/dL; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w 2210931642698526861
      // 0e5: lload 4
      // 0e7: invokedynamic ß (Ljava/lang/Object;JJ)La/CJF; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w 2212307011685042789
      // 0ef: lload 4
      // 0f1: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w 2.0
      // 0f9: dmul
      // 0fa: invokestatic java/lang/Math.max (DD)D
      // 0fd: ldc2_w 0.5
      // 100: dmul
      // 101: dstore 10
      // 103: new a/Wr
      // 106: dup
      // 107: aload 9
      // 109: ldc2_w 2211921683986163285
      // 10c: lload 4
      // 10e: invokedynamic ß (Ljava/lang/Object;JJ)La/pL; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 9
      // 115: ldc2_w 2211193778972341439
      // 118: lload 4
      // 11a: invokedynamic ß (Ljava/lang/Object;JJ)La/pL; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: invokespecial a/Wr.<init> (La/pL;La/pL;)V
      // 122: ldc2_w 2209658290827636527
      // 125: lload 4
      // 127: invokedynamic ß (Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: dload 10
      // 12e: dload 10
      // 130: dload 10
      // 132: dload 10
      // 134: ldc2_w 2212936326541349863
      // 137: lload 4
      // 139: invokedynamic ß (Ljava/lang/Object;DDDDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: astore 12
      // 140: aload 7
      // 142: aload 12
      // 144: ldc2_w 2210067805079227846
      // 147: lload 4
      // 149: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: areturn
      // try (38 -> 43): 44 java/lang/MatchException
      // try (41 -> 49): 50 java/lang/MatchException
      // try (61 -> 66): 67 java/lang/MatchException
      // try (64 -> 72): 73 java/lang/MatchException
      // try (79 -> 83): 83 java/lang/MatchException
   }

   public ls A(TD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/MD.a J
      // 003: ldc2_w 105286658477529
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 5601308534775
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -5445447858346804525
      // 014: lload 2
      // 015: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 1
      // 01b: dup
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01f: pop
      // 020: astore 7
      // 022: astore 6
      // 024: bipush 0
      // 025: istore 8
      // 027: aload 7
      // 029: aload 6
      // 02b: ifnull 0c9
      // 02e: iload 8
      // 030: invokedynamic typeSwitch (La/TD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/e_, a/re, a/cu ]
      // 035: tableswitch 37 0 2 57 87 146
      // 050: ldc2_w -5446911775675836226
      // 053: lload 2
      // 054: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: new java/lang/MatchException
      // 05d: dup
      // 05e: aconst_null
      // 05f: aconst_null
      // 060: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 063: athrow
      // 064: ldc2_w -5446911775675836226
      // 067: lload 2
      // 068: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 7
      // 070: checkcast a/e_
      // 073: astore 9
      // 075: aload 9
      // 077: ldc2_w -5447075880816561925
      // 07a: lload 2
      // 07b: invokedynamic ß (Ljava/lang/Object;JJ)La/FO; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -5442704385219328444
      // 083: lload 2
      // 084: invokedynamic ß (Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: goto 12a
      // 08c: aload 7
      // 08e: checkcast a/re
      // 091: astore 10
      // 093: aload 10
      // 095: ldc2_w -5446749328463141888
      // 098: lload 2
      // 099: invokedynamic ß (Ljava/lang/Object;JJ)La/CEP; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w -5446069202501494517
      // 0a1: lload 2
      // 0a2: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 10
      // 0a9: ldc2_w -5446749328463141888
      // 0ac: lload 2
      // 0ad: invokedynamic ß (Ljava/lang/Object;JJ)La/CEP; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -5443883127262497213
      // 0b5: lload 2
      // 0b6: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w -5444912878385653228
      // 0be: lload 2
      // 0bf: invokedynamic Ä (DDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: goto 12a
      // 0c7: aload 7
      // 0c9: checkcast a/cu
      // 0cc: astore 11
      // 0ce: aload 0
      // 0cf: getfield a/MD.h Ljava/util/Map;
      // 0d2: aload 11
      // 0d4: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0d9: checkcast a/ls
      // 0dc: astore 12
      // 0de: aload 12
      // 0e0: aload 6
      // 0e2: ifnull 127
      // 0e5: ifnonnull 125
      // 0e8: goto 0f5
      // 0eb: ldc2_w -5446911775675836226
      // 0ee: lload 2
      // 0ef: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: aload 11
      // 0f8: lload 4
      // 0fa: bipush 2
      // 0fb: anewarray 4
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 1
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: ldc2_w -5445615039441919046
      // 10f: lload 2
      // 110: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: astore 12
      // 117: aload 0
      // 118: getfield a/MD.h Ljava/util/Map;
      // 11b: aload 11
      // 11d: aload 12
      // 11f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 124: pop
      // 125: aload 12
      // 127: goto 12a
      // 12a: areturn
      // try (21 -> 27): 27 java/lang/MatchException
      // try (24 -> 37): 37 java/lang/MatchException
      // try (82 -> 86): 87 java/lang/MatchException
   }

   private ls x(Object[] param1) {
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
      // 0c: getstatic a/MD.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6180413580821093244
      // 15: lload 2
      // 16: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aconst_null
      // 1c: astore 6
      // 1e: aload 1
      // 1f: bipush 0
      // 20: aaload
      // 21: checkcast a/cu
      // 24: ldc2_w -6187834511075655166
      // 27: lload 2
      // 28: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 7
      // 2f: astore 5
      // 31: aload 7
      // 33: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 38: astore 8
      // 3a: aload 8
      // 3c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 41: ifeq c0
      // 44: aload 8
      // 46: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b: checkcast a/TD
      // 4e: astore 9
      // 50: aload 0
      // 51: aload 9
      // 53: ldc2_w -6179576634247779099
      // 56: lload 2
      // 57: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: lload 2
      // 5d: lconst_1
      // 5e: lcmp
      // 5f: ifle c8
      // 62: aload 5
      // 64: ifnull c8
      // 67: aload 9
      // 69: ldc2_w -6181051672318377906
      // 6c: lload 2
      // 6d: invokedynamic ß (Ljava/lang/Object;JJ)La/Lr; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w -6187943963434943348
      // 75: lload 2
      // 76: invokedynamic ß (Ljava/lang/Object;JJ)La/Gz; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ldc2_w -6180002422413074253
      // 7e: lload 2
      // 7f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: astore 10
      // 86: aload 6
      // 88: aload 5
      // 8a: ifnull ae
      // 8d: ifnonnull ac
      // 90: goto 9d
      // 93: ldc2_w -6179063996276537623
      // 96: lload 2
      // 97: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: aload 10
      // 9f: goto b9
      // a2: ldc2_w -6179063996276537623
      // a5: lload 2
      // a6: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: aload 6
      // ae: aload 10
      // b0: ldc2_w -6180477434226738857
      // b3: lload 2
      // b4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: astore 6
      // bb: aload 5
      // bd: ifnonnull 3a
      // c0: lconst_1
      // c1: lload 2
      // c2: lcmp
      // c3: ifgt f8
      // c6: aload 6
      // c8: aload 5
      // ca: ifnull f5
      // cd: ifnonnull f8
      // d0: goto dd
      // d3: ldc2_w -6179063996276537623
      // d6: lload 2
      // d7: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: dconst_0
      // de: dconst_0
      // df: ldc2_w -6180935384073731005
      // e2: lload 2
      // e3: invokedynamic Ä (DDJJ)La/ls; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e8: goto f5
      // eb: ldc2_w -6179063996276537623
      // ee: lload 2
      // ef: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: athrow
      // f5: goto fa
      // f8: aload 6
      // fa: areturn
      // try (58 -> 62): 63 java/lang/MatchException
      // try (61 -> 69): 69 java/lang/MatchException
      // try (86 -> 89): 90 java/lang/MatchException
      // try (88 -> 99): 100 java/lang/MatchException
   }

   static {
      a();
      long var0 = a ^ 103612147639892L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3281600440401004256L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 62;
         case 1 -> 38;
         case 2 -> 46;
         case 3 -> 4;
         case 4 -> 5;
         case 5 -> 9;
         case 6 -> 18;
         case 7 -> 51;
         case 8 -> 29;
         case 9 -> 49;
         case 10 -> 47;
         case 11 -> 24;
         case 12 -> 35;
         case 13 -> 0;
         case 14 -> 42;
         case 15 -> 28;
         case 16 -> 31;
         case 17 -> 56;
         case 18 -> 53;
         case 19 -> 39;
         case 20 -> 6;
         case 21 -> 23;
         case 22 -> 8;
         case 23 -> 57;
         case 24 -> 59;
         case 25 -> 44;
         case 26 -> 17;
         case 27 -> 14;
         case 28 -> 27;
         case 29 -> 30;
         case 30 -> 43;
         case 31 -> 60;
         case 32 -> 36;
         case 33 -> 63;
         case 34 -> 16;
         case 35 -> 19;
         case 36 -> 26;
         case 37 -> 22;
         case 38 -> 10;
         case 39 -> 20;
         case 40 -> 1;
         case 41 -> 2;
         case 42 -> 7;
         case 43 -> 21;
         case 44 -> 37;
         case 45 -> 13;
         case 46 -> 34;
         case 47 -> 48;
         case 48 -> 52;
         case 49 -> 15;
         case 50 -> 41;
         case 51 -> 50;
         case 52 -> 61;
         case 53 -> 40;
         case 54 -> 11;
         case 55 -> 58;
         case 56 -> 25;
         case 57 -> 45;
         case 58 -> 54;
         case 59 -> 33;
         case 60 -> 32;
         case 61 -> 3;
         case 62 -> 55;
         default -> 12;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "B\u001a\b\u0002>";
      c[1] = "H\u001a\u001f\u0015\u0002m=:\u0014\u001a\u0013\"@\"\u0007\u001d\u001ak(";
      c[2] = "\"\u001baF";
      c[3] = "%@S2\"MP`X=3\u00021nS67XE";
      c[4] = "\u0002{\u001e\u0014";
      c[5] = "B\u0012.M\r)I\u001d?\u0002n$\\\u00100i[&M\u0003,EL+";
      c[6] = double.class;
      d[6] = "java/lang/Double";
      c[7] = "W|_],g\"\\TR=(CR_Y9r7";
      c[8] = "uEcT";
      c[9] = "'>&\u0015bH96<Z\u0000T>+";
      c[10] = "-\u0017\u0005 ";
      c[11] = "Es*e";
      c[12] = "`^\u0002\u0012G~\u0015~\t\u001dV1tp\u0002\u0016Rk\u0000";
      c[13] = "K\u00194H@\u001d>9?GQR_74LU\b+";
      c[14] = "\u0004\u001a[\u0003rlq:P\fc#\u00104[\u0007gyd";
      c[15] = " '\u0014|";
      c[16] = "\u0007\u000f%;";
      c[17] = "\u00151\u000bv";
      c[18] = "9\u0010YR";
      c[19] = "mPTz";
      c[20] = "giMq";
      c[21] = "leip";
      c[22] = "Vw2H&";
      c[23] = "B\fdl";
      c[24] = "#^V\u0006\b";
      c[25] = "Wvs\u0002]K\"Vx\rL\u0004CXs\u0006H^7";
      c[26] = "g\b6\u0005";
      c[27] = "T>\u001f\u0010";
      c[28] = "\u0013U\u001c}";
      c[29] = "#za-";
      c[30] = boolean.class;
      d[30] = "java/lang/Boolean";
      c[31] = "=5$1\b9H\u0015/>\u0019v)\u001b$5\u001d,]";
      c[32] = "\u00067&R";
      c[33] = "cq57";
      c[34] = "\u0014lb\u0011";
      c[35] = "Q+\u001dk\u007f";
      c[36] = "J\u0016\u00127|!?6\u00198mn^8\u00123i4*";
      c[37] = "|)>0";
      c[38] = "vX\u001dy";
      c[39] = "M\u001d\u007f~a;F\u0012n1\u00005M\u0019jk";
      c[40] = "W<]z`bU?K$^Vq\u0003\u0018$':Y2\u0015!#f7";
      c[41] = "\u0019h\b8/_\tnEiV\u0003`-Y-h\u0000Q \\)4n\\\u007fNj8_QzJ6V";
      c[42] = "y[+J\u001dV+\u000e\u007fB~rB\u000e+Q@Rs\u0003.U\u001c<~\\<\u0016\u0010\rsY8J~\u0000,K{FO\r)O'(BR;\f+\u0019OW?PE\u0013\u0017R Q/AB\u0006(2";
      c[43] = "ch-\u0017>tes&Z[uZr+G8fbo%K:\u000fac&D8e36rL[";
      c[44] = "\u0012xUS3JC:T\u000bU(y<\u0000\f7\u0015\u0013nUX?v\u00159\u0011\u00050\u001a\u0016:\u0004\u0019UM\u0010i\u000b\u0001?\u001fE=\u0003b";
      c[45] = "9$\b\u001dNx??\u0003P+\u007f\u0000>\u000eMHj8#\u0000AJ\u0003;/\u0003NHiizWF+";
      c[46] = "[I\u0007Vqk\u0012\r\u0007AIQPqTA0$L@YD4x\"";
      c[47] = "Iz\u0015=\u0012\n\u0000>\u0015**8mB\u0010zE\u0007T{E&\u001a\u00190";
      c[48] = "C3`ZO?N,i^/g@T<\rVq\f*2\u0007C~~";
      c[49] = "\u0014bK\\6$\u0012y@\u0011S\u0006-?\u001f\f#>AnD\u0010/_\u0016i@\u000f05D<\u0014\u0007S";
      c[50] = "Dx\u0017/0\u0014Bc\u001cbU4}b\u0011\u007f6\u0006E\u007f\u001fs4oFs\u001c|6\u0005\u0014&HtU";
      c[51] = "M\u0000\u0001Z\u0005\u0018J\r\u0012\u0006gt#W\u0015\u0018YF\u0012Z\u0010\u001c\u0005(";
      c[52] = "y/,\n`)+s8K]:|H(L2:tq}\u0010m$\u0010";
      c[53] = "w@!]\u0016\u0003p\u001a\"Zqo\u0015&sP\u0013\u000b(\u0019~O\u001a\u000fH";
      c[54] = "zb\u001f\u0017_;brO\u0018$\u0010G\u000bM\u0017]uv:@\u0012Y)\u0018";
      c[55] = "EZ]}Bw\u0017\u000f\tu!@!3\u000fqX#\u0010\u0002\u0002t\\\u007f~";
      c[56] = "87(D\u0006w8?sQ<}^0&PMj >,EB\u0018";
      c[57] = "lz{SJ#k xT-c\u0016\u001crD_jn$mW_iS";
      c[58] = "\u0016o$5Y\u0006H.$z%=L\u0011\u007f)\\T\u001a r,X\bt";
      c[59] = "\u0001T\u000eL4\u0000\fW\u0004CQ^l\u0011\u0004S3Y\u0006CQ\u0007;:";
      c[60] = "p+\u000eN\u0002Ns)\rLbsmK\u000b\u0018\u001b\u0011{z\u0006\u001d\u001fM\u0015";
      c[61] = "zt\u0015\u001a\u0001\u0001(!A\u0012b6 \u001dG\u0016\u001bU/,J\u0013\u001f\tA";
      c[62] = "C,=!MqE76l(@z6;qKcB+5}I\nF !.F;K%%r(";
      c[63] = "txRwNa!$\ri*&RF\u0001eSfpw\f`W:\u001e";
      c[64] = "1d\f?\u0006|2/Cl~#n_\u001cj\u0007wn9\u001ei\u0011)P";
      c[65] = "\u0010#QHE\u0010\u001d<XL%HLD\r\u001f\\^_:\u0003\u0015IQ-";
      c[66] = "\u001fMdDrcA\fd\u000b\u000eX#3?Xw1\u0013\u00022]sm}";
      c[67] = "YF\r\u0003\"$\u000b\u001a\u0019B\u001f7z!\tEp7T\u0018\\\u0019/)0";
      c[68] = "\u00149)tD[\u0007<?8>O\u0016%4.Z\\w:m+@K\u0018 > D1";
      c[69] = "B6<\nv>W#f\u001cF-eXn\u000b%>Jbc\b/1/";
      c[70] = "aj;O6Ubi.SS\u007fnT-C)\u0002od*N:^\r";
      c[71] = "C\u0006VG\\lE\u001d]\n9~z_B\u0017F*\u0011[R\u001aG\u0017A\u0015R\t\u0004|E\u0005_\b9";
      c[72] = "2}\bcL^4f\u0003.)l\u000bg\u000e3JL3z\u0000?H%0v\u00030JOb#W8)";
      c[73] = "<bj$1\u0000n7>,R\n\u0007l\u007f>5Q62j\"?j<bj$1\u0000n7>,R";
      c[74] = "U`\u0018\u001bfkS{\u0013V\u0003[lz\u001eK`yTg\u0010Gb\u0010Wk\u0013H`z\u0005>G@\u0003";
      c[75] = "DMP*\u0004$FNFt:\u0010vr\u0015tC|JC\u0018qG $";
      c[76] = "\u0005j\u000f#:/W6\u001bb\u0007\u00176\r]5~~\u0002<P0z\"l";
      c[77] = " d3Y{x#f0[\u001bE:\u00046\u000fb'+5;\nf{E";
      c[78] = "\"\u001eCR6~$\u0005H\u001fSt\u001b\u0004E\u00020l#\u0019K\u000e2\u0005 \u0015H\u00010or@\u001c\tS";
      c[79] = "8w\u0001k\u0019A>l\n&|Z\u0001*U;\f[m{\u000e'\u0000::|\n8\u001fPh)^0|";
      c[80] = "b\u0018(&aSd\u0003#k\u0004X[\u0002.vgAc\u001f ze(`\u0013#ugB2Fw}\u0004";
      c[81] = "\u0002F\u0016\u001d\u0006pP\u0013B\u0015eG~/D\u0011\u001c$W\u001eI\u0014\u0018x9";
      c[82] = "\u0019ku\u007fqH\u0015ka\u0012v(\r?%*rF\u00190w\u0012";
      c[83] = "=wxB\u0002^o\",Ja\u007f\u0006%\u007fN\u0003Wlw*\u001a\u000b4=wxB\u0002^o\",Ja";
      c[84] = "w\u001d^_\\-\u007f\n_\u0019:3\u001cI\u000fIX4v\u001bZ\u001dPW";
      c[85] = "y+\t#3$,k\u001d0\u0002/q\u0014\u0000pz*sx\u0003so6\u0016";
      c[86] = "xd\njd\u0000-8Ut\u0000G/ZYxy\u0007|kT}}[\u0012";
      c[87] = "mP\u001b<:}?\u0005O4YJ-9I0 )8\bD5$uV";
      c[88] = "U_<)JK\u0004\u0004 %+_\u0010\t%4Q[\u000b\u0003&Y\u0014A\u0005\u0004:h\u0013\u001b\u0006\u0003]";
      c[89] = "SAXEmn\u001a\u0005XRUT@y\u000bR,!DH\u0006W(}*";
      c[90] = "\u0005[C\u0005\\*W\u000e\u0017\r?\u000f>\u000eC\u001e\u0001.\u000f\u0003F\u001a]@\u0002\\TYQq\u000fYP\u0005?{W\\O\u0004U)\u0002\bGg";
      c[91] = "\u0019V\u0014\u0001&9\u001fM\u001fLC\u000b \u000b@Q3#LZ\u001bM?B\u001b]\u001fR (I\bKZC";
      c[92] = "\u0011uO74,\u0013vYi\n\u0018\tJ\nist\u001f{\u0007lw(q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, MD.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2765424631940628L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2765424631940628L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2765424631940628L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 'h' && var8 != 181 && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/MD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
