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

public class D8 {
   private volatile Map<d9, WN> y = Map.of();
   private volatile List<WN> f = List.of();
   private volatile List<WN> S = List.of();
   private volatile List<WN> P = List.of();
   private static final long a = odd.gd(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[13];
   private static final String[] g = new String[13];

   public void o(fg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/D8.a J
      // 003: ldc2_w 63990815660488
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 27166906806110
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 7617593429981555385
      // 014: lload 2
      // 015: invokedynamic Í (JJ)I bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 6
      // 01c: aload 1
      // 01d: ifnonnull 02b
      // 020: return
      // 021: ldc2_w 7617680061243433100
      // 024: lload 2
      // 025: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: athrow
      // 02b: new java/util/LinkedHashMap
      // 02e: dup
      // 02f: invokespecial java/util/LinkedHashMap.<init> ()V
      // 032: astore 7
      // 034: new java/util/ArrayList
      // 037: dup
      // 038: invokespecial java/util/ArrayList.<init> ()V
      // 03b: astore 8
      // 03d: new java/util/ArrayList
      // 040: dup
      // 041: invokespecial java/util/ArrayList.<init> ()V
      // 044: astore 9
      // 046: aload 1
      // 047: invokevirtual a/fg.lG ()Ljava/util/List;
      // 04a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 04f: astore 10
      // 051: aload 10
      // 053: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 058: ifeq 12c
      // 05b: aload 10
      // 05d: iload 6
      // 05f: ifeq 053
      // 062: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 067: checkcast a/sf
      // 06a: astore 11
      // 06c: iload 6
      // 06e: ifeq 169
      // 071: aload 11
      // 073: invokevirtual a/sf.R9 ()[I
      // 076: astore 12
      // 078: aload 11
      // 07a: invokevirtual a/sf.wG ()La/C0E;
      // 07d: invokestatic a/VP.z (La/C0E;)La/pI;
      // 080: astore 13
      // 082: aload 12
      // 084: invokestatic a/Pb.S ([I)Z
      // 087: ifne 051
      // 08a: aload 13
      // 08c: ifnonnull 0a1
      // 08f: iload 6
      // 091: ifne 051
      // 094: goto 0a1
      // 097: ldc2_w 7617680061243433100
      // 09a: lload 2
      // 09b: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 12
      // 0a3: invokestatic a/Pb.V ([I)La/d9;
      // 0a6: astore 14
      // 0a8: aload 7
      // 0aa: aload 14
      // 0ac: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0b1: ifeq 0c6
      // 0b4: iload 6
      // 0b6: ifne 051
      // 0b9: goto 0c6
      // 0bc: ldc2_w 7617680061243433100
      // 0bf: lload 2
      // 0c0: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: new a/TC
      // 0c9: dup
      // 0ca: aload 12
      // 0cc: aload 11
      // 0ce: invokevirtual a/sf.R6 ()[I
      // 0d1: invokestatic a/Pb.Z ([I)Ljava/lang/String;
      // 0d4: aload 13
      // 0d6: invokedynamic get (La/pI;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/D8.lambda$refresh$0 (La/pI;)La/pI;, ()La/pI; ]
      // 0db: invokespecial a/TC.<init> ([ILjava/lang/String;Ljava/util/function/Supplier;)V
      // 0de: astore 15
      // 0e0: aload 7
      // 0e2: aload 14
      // 0e4: aload 15
      // 0e6: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0eb: pop
      // 0ec: aload 8
      // 0ee: iload 6
      // 0f0: ifeq 11f
      // 0f3: aload 15
      // 0f5: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0fa: pop
      // 0fb: aload 11
      // 0fd: invokevirtual a/sf.EG ()Z
      // 100: ifeq 127
      // 103: goto 110
      // 106: ldc2_w 7617680061243433100
      // 109: lload 2
      // 10a: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 9
      // 112: goto 11f
      // 115: ldc2_w 7617680061243433100
      // 118: lload 2
      // 119: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 15
      // 121: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 126: pop
      // 127: iload 6
      // 129: ifne 051
      // 12c: aload 0
      // 12d: aload 7
      // 12f: invokestatic java/util/Collections.unmodifiableMap (Ljava/util/Map;)Ljava/util/Map;
      // 132: putfield a/D8.y Ljava/util/Map;
      // 135: aload 0
      // 136: aload 8
      // 138: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 13b: putfield a/D8.f Ljava/util/List;
      // 13e: aload 0
      // 13f: aload 9
      // 141: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 144: putfield a/D8.S Ljava/util/List;
      // 147: aload 0
      // 148: aload 0
      // 149: aload 1
      // 14a: invokevirtual a/fg._8 ()La/Mt;
      // 14d: lload 4
      // 14f: dup2_x1
      // 150: pop2
      // 151: bipush 2
      // 152: anewarray 4
      // 155: dup_x1
      // 156: swap
      // 157: bipush 1
      // 158: swap
      // 159: aastore
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 160: bipush 0
      // 161: swap
      // 162: aastore
      // 163: invokevirtual a/D8.W ([Ljava/lang/Object;)Ljava/util/List;
      // 166: putfield a/D8.P Ljava/util/List;
      // 169: return
      // try (14 -> 17): 17 a/Pl
      // try (58 -> 62): 63 a/Pl
      // try (70 -> 76): 77 a/Pl
      // try (91 -> 105): 106 a/Pl
      // try (99 -> 111): 112 a/Pl
   }

   public WN h(int[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/D8.a J
      // 03: ldc2_w 68444790972671
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8034381403678076018
      // 0b: lload 2
      // 0c: invokedynamic Í (JJ)I bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: iload 4
      // 16: ifeq 47
      // 19: invokestatic a/Pb.S ([I)Z
      // 1c: ifeq 3a
      // 1f: goto 2c
      // 22: ldc2_w -8034303173724710469
      // 25: lload 2
      // 26: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aconst_null
      // 2d: goto 4a
      // 30: ldc2_w -8034303173724710469
      // 33: lload 2
      // 34: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: getfield a/D8.y Ljava/util/Map;
      // 3e: aload 1
      // 3f: invokestatic a/Pb.V ([I)La/d9;
      // 42: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 47: checkcast a/WN
      // 4a: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   public List<WN> S() {
      return this.f;
   }

   public List<WN> Y() {
      return this.P;
   }

   public boolean X(int[] var1) {
      long var2 = a ^ 137199155284329L;
      int var10000 = b<"Í">(8725343681571432173L, var2);
      Iterator var5 = this.P.iterator();
      int var4 = var10000;

      while (var5.hasNext()) {
         WN var6 = (WN)var5.next();

         label42: {
            label41: {
               try {
                  var9 = var6;
                  if (var4 != 0) {
                     break label41;
                  }

                  if (var6 == null) {
                     break label42;
                  }
               } catch (Pl var8) {
                  throw b<"Í">(var8, 8725206806978211885L, var2);
               }

               var9 = var6;
            }

            try {
               boolean var10 = Pb.j(var9.l(), var1);
               if (var4 != 0) {
                  return var10;
               }

               if (var10) {
                  return true;
               }
            } catch (Pl var7) {
               throw b<"Í">(var7, 8725206806978211885L, var2);
            }
         }

         if (var4 != 0) {
            break;
         }
      }

      return false;
   }

   public List<nk> T(int[] param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/D8.a J
      // 003: ldc2_w 6424277907894
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 140201601679589
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w 705337562128242226
      // 014: lload 3
      // 015: invokedynamic Í (JJ)I bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: new java/util/ArrayList
      // 01d: dup
      // 01e: aload 0
      // 01f: getfield a/D8.P Ljava/util/List;
      // 022: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 025: astore 8
      // 027: istore 7
      // 029: aload 8
      // 02b: invokeinterface java/util/List.size ()I 1
      // 030: sipush 13558
      // 033: ldc2_w 2384570324112905881
      // 036: lload 3
      // 037: lxor
      // 038: invokedynamic r (IJ)I bsm=a/D8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: if_icmpge 04e
      // 040: aload 8
      // 042: aconst_null
      // 043: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 048: pop
      // 049: iload 7
      // 04b: ifeq 029
      // 04e: aload 0
      // 04f: aload 1
      // 050: invokevirtual a/D8.h ([I)La/WN;
      // 053: astore 9
      // 055: aload 9
      // 057: ifnull 10a
      // 05a: iload 2
      // 05b: dup
      // 05c: istore 13
      // 05e: iload 7
      // 060: ifne 0a7
      // 063: iflt 08a
      // 066: goto 073
      // 069: ldc2_w 705183065620005106
      // 06c: lload 3
      // 06d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: iload 13
      // 075: sipush 9013
      // 078: ldc2_w 8533241819348140376
      // 07b: lload 3
      // 07c: lxor
      // 07d: invokedynamic r (IJ)I bsm=a/D8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ixor
      // 083: istore 14
      // 085: iload 7
      // 087: ifeq 266
      // 08a: iload 13
      // 08c: sipush 17551
      // 08f: ldc2_w 1175419867163125475
      // 092: lload 3
      // 093: lxor
      // 094: invokedynamic r (IJ)I bsm=a/D8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ixor
      // 09a: goto 0a7
      // 09d: ldc2_w 705183065620005106
      // 0a0: lload 3
      // 0a1: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: istore 14
      // 0a9: iload 7
      // 0ab: ifeq 266
      // 0ae: iload 2
      // 0af: aload 8
      // 0b1: invokeinterface java/util/List.size ()I 1
      // 0b6: iload 7
      // 0b8: ifne 102
      // 0bb: goto 0c8
      // 0be: ldc2_w 705183065620005106
      // 0c1: lload 3
      // 0c2: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: swap
      // 0c9: dup_x1
      // 0ca: istore 13
      // 0cc: if_icmplt 0e6
      // 0cf: iload 13
      // 0d1: sipush 21271
      // 0d4: ldc2_w 7634734858592022905
      // 0d7: lload 3
      // 0d8: lxor
      // 0d9: invokedynamic r (IJ)I bsm=a/D8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ixor
      // 0df: istore 14
      // 0e1: iload 7
      // 0e3: ifeq 266
      // 0e6: iload 13
      // 0e8: sipush 6706
      // 0eb: ldc2_w 602854520111085657
      // 0ee: lload 3
      // 0ef: lxor
      // 0f0: invokedynamic r (IJ)I bsm=a/D8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: goto 102
      // 0f8: ldc2_w 705183065620005106
      // 0fb: lload 3
      // 0fc: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: ixor
      // 103: istore 14
      // 105: iload 7
      // 107: ifeq 266
      // 10a: aload 0
      // 10b: lload 5
      // 10d: aload 8
      // 10f: bipush 2
      // 110: anewarray 4
      // 113: dup_x1
      // 114: swap
      // 115: bipush 1
      // 116: swap
      // 117: aastore
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: invokevirtual a/D8.m ([Ljava/lang/Object;)Ljava/util/List;
      // 124: areturn
      // 125: bipush -1
      // 126: istore 10
      // 128: bipush 0
      // 129: istore 11
      // 12b: iload 11
      // 12d: aload 8
      // 12f: invokeinterface java/util/List.size ()I 1
      // 134: if_icmpge 1ac
      // 137: aload 8
      // 139: iload 11
      // 13b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 140: iload 7
      // 142: ifne 223
      // 145: checkcast a/WN
      // 148: astore 12
      // 14a: iload 7
      // 14c: ifne 1a7
      // 14f: aload 12
      // 151: ifnull 197
      // 154: goto 161
      // 157: ldc2_w 705183065620005106
      // 15a: lload 3
      // 15b: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aload 12
      // 163: invokeinterface a/WN.l ()[I 1
      // 168: aload 1
      // 169: invokestatic a/Pb.j ([I[I)Z
      // 16c: iload 7
      // 16e: ifne 190
      // 171: goto 17e
      // 174: ldc2_w 705183065620005106
      // 177: lload 3
      // 178: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: ifeq 197
      // 181: goto 18e
      // 184: ldc2_w 705183065620005106
      // 187: lload 3
      // 188: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: iload 11
      // 190: istore 10
      // 192: iload 7
      // 194: ifeq 1ac
      // 197: iinc 11 1
      // 19a: goto 1a7
      // 19d: ldc2_w 705183065620005106
      // 1a0: lload 3
      // 1a1: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: iload 7
      // 1a9: ifeq 12b
      // 1ac: iload 10
      // 1ae: iload 7
      // 1b0: ifne 1ef
      // 1b3: iload 2
      // 1b4: if_icmpne 1e0
      // 1b7: goto 1c4
      // 1ba: ldc2_w 705183065620005106
      // 1bd: lload 3
      // 1be: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: aload 8
      // 1c6: iload 2
      // 1c7: aconst_null
      // 1c8: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 1cd: pop
      // 1ce: iload 7
      // 1d0: ifeq 224
      // 1d3: goto 1e0
      // 1d6: ldc2_w 705183065620005106
      // 1d9: lload 3
      // 1da: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: iload 10
      // 1e2: goto 1ef
      // 1e5: ldc2_w 705183065620005106
      // 1e8: lload 3
      // 1e9: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: iflt 219
      // 1f2: aload 8
      // 1f4: iload 2
      // 1f5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1fa: checkcast a/WN
      // 1fd: astore 11
      // 1ff: aload 8
      // 201: iload 2
      // 202: aload 9
      // 204: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 209: pop
      // 20a: aload 8
      // 20c: iload 10
      // 20e: aload 11
      // 210: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 215: pop
      // 216: goto 224
      // 219: aload 8
      // 21b: iload 2
      // 21c: aload 9
      // 21e: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 223: pop
      // 224: aload 0
      // 225: lload 5
      // 227: aload 8
      // 229: bipush 2
      // 22a: anewarray 4
      // 22d: dup_x1
      // 22e: swap
      // 22f: bipush 1
      // 230: swap
      // 231: aastore
      // 232: dup_x2
      // 233: dup_x2
      // 234: pop
      // 235: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 238: bipush 0
      // 239: swap
      // 23a: aastore
      // 23b: invokevirtual a/D8.m ([Ljava/lang/Object;)Ljava/util/List;
      // 23e: ldc2_w 704943123717875434
      // 241: lload 3
      // 242: invokedynamic Í (JJ)Z bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: ifeq 265
      // 24a: iinc 7 1
      // 24d: iload 7
      // 24f: ldc2_w 705264462046455302
      // 252: lload 3
      // 253: invokedynamic Í (IJJ)V bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: goto 265
      // 25b: ldc2_w 705183065620005106
      // 25e: lload 3
      // 25f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: athrow
      // 265: areturn
      // 266: iload 14
      // 268: iload 13
      // 26a: ixor
      // 26b: sipush 9013
      // 26e: ldc2_w 8533241819348140376
      // 271: lload 3
      // 272: lxor
      // 273: invokedynamic r (IJ)I bsm=a/D8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: ixor
      // 279: tableswitch 31 0 3 -459 -367 -367 -340
      // 298: aconst_null
      // 299: athrow
      // try (43 -> 46): 47 a/Pl
      // try (59 -> 68): 69 a/Pl
      // try (74 -> 81): 82 a/Pl
      // try (98 -> 106): 107 a/Pl
      // try (149 -> 153): 154 a/Pl
      // try (151 -> 164): 165 a/Pl
      // try (158 -> 170): 171 a/Pl
      // try (177 -> 180): 181 a/Pl
      // try (187 -> 192): 193 a/Pl
      // try (190 -> 204): 205 a/Pl
      // try (197 -> 210): 211 a/Pl
      // try (237 -> 264): 265 a/Pl
   }

   private List W(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/D8.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 8544634868747905391
      // 015: lload 2
      // 016: invokedynamic Í (JJ)I bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: istore 5
      // 01d: aload 0
      // 01e: getfield a/D8.f Ljava/util/List;
      // 021: invokeinterface java/util/List.isEmpty ()Z 1
      // 026: iload 5
      // 028: ifne 056
      // 02b: ifeq 049
      // 02e: goto 03b
      // 031: ldc2_w 8544499068701818799
      // 034: lload 2
      // 035: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: invokestatic java/util/List.of ()Ljava/util/List;
      // 03e: areturn
      // 03f: ldc2_w 8544499068701818799
      // 042: lload 2
      // 043: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: sipush 13558
      // 04c: ldc2_w 2384597667187943876
      // 04f: lload 2
      // 050: lxor
      // 051: invokedynamic r (IJ)I bsm=a/D8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: anewarray 214
      // 059: astore 6
      // 05b: new java/util/HashSet
      // 05e: dup
      // 05f: invokespecial java/util/HashSet.<init> ()V
      // 062: astore 7
      // 064: bipush 0
      // 065: istore 8
      // 067: aload 1
      // 068: bipush 1
      // 069: aaload
      // 06a: checkcast a/Mt
      // 06d: invokevirtual a/Mt.g ()Ljava/util/List;
      // 070: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 075: astore 9
      // 077: aload 9
      // 079: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07e: ifeq 115
      // 081: aload 9
      // 083: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 088: checkcast a/nk
      // 08b: astore 10
      // 08d: iload 5
      // 08f: ifne 172
      // 092: aload 0
      // 093: aload 10
      // 095: invokevirtual a/nk.d ()[I
      // 098: invokevirtual a/D8.h ([I)La/WN;
      // 09b: astore 11
      // 09d: aload 11
      // 09f: iload 5
      // 0a1: ifne 0bc
      // 0a4: ifnull 077
      // 0a7: goto 0b4
      // 0aa: ldc2_w 8544499068701818799
      // 0ad: lload 2
      // 0ae: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 6
      // 0b6: aload 10
      // 0b8: invokevirtual a/nk.p ()I
      // 0bb: aaload
      // 0bc: ifnonnull 077
      // 0bf: aload 7
      // 0c1: aload 11
      // 0c3: invokeinterface a/WN.l ()[I 1
      // 0c8: invokestatic a/Pb.Z ([I)Ljava/lang/String;
      // 0cb: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 0d0: lload 2
      // 0d1: lconst_0
      // 0d2: lcmp
      // 0d3: ifle 112
      // 0d6: iload 5
      // 0d8: ifne 10e
      // 0db: ifne 103
      // 0de: goto 0eb
      // 0e1: ldc2_w 8544499068701818799
      // 0e4: lload 2
      // 0e5: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: iload 5
      // 0ed: lload 2
      // 0ee: lconst_1
      // 0ef: lcmp
      // 0f0: ifle 07e
      // 0f3: ifeq 077
      // 0f6: goto 103
      // 0f9: ldc2_w 8544499068701818799
      // 0fc: lload 2
      // 0fd: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 6
      // 105: aload 10
      // 107: invokevirtual a/nk.p ()I
      // 10a: aload 11
      // 10c: aastore
      // 10d: bipush 1
      // 10e: istore 8
      // 110: iload 5
      // 112: ifeq 077
      // 115: lconst_0
      // 116: lload 2
      // 117: lcmp
      // 118: ifge 172
      // 11b: iload 8
      // 11d: ifne 172
      // 120: aload 0
      // 121: getfield a/D8.S Ljava/util/List;
      // 124: astore 9
      // 126: bipush 0
      // 127: istore 10
      // 129: iload 10
      // 12b: aload 9
      // 12d: invokeinterface java/util/List.size ()I 1
      // 132: aload 6
      // 134: arraylength
      // 135: invokestatic java/lang/Math.min (II)I
      // 138: if_icmpge 172
      // 13b: aload 6
      // 13d: iload 5
      // 13f: lload 2
      // 140: lconst_1
      // 141: lcmp
      // 142: ifle 14a
      // 145: ifne 174
      // 148: iload 10
      // 14a: aload 9
      // 14c: iload 10
      // 14e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 153: checkcast a/WN
      // 156: aastore
      // 157: iload 5
      // 159: iinc 10 1
      // 15c: ifeq 129
      // 15f: lload 2
      // 160: lconst_0
      // 161: lcmp
      // 162: ifle 13b
      // 165: goto 172
      // 168: ldc2_w 8544499068701818799
      // 16b: lload 2
      // 16c: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 6
      // 174: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 177: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
      // 17a: areturn
      // try (16 -> 22): 23 a/Pl
      // try (21 -> 29): 29 a/Pl
      // try (67 -> 71): 72 a/Pl
      // try (81 -> 93): 94 a/Pl
      // try (92 -> 104): 105 a/Pl
      // try (136 -> 152): 157 a/Pl
   }

   private List m(Object[] param1) {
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
      // 0e: checkcast java/util/List
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/D8.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: new java/util/ArrayList
      // 1c: dup
      // 1d: invokespecial java/util/ArrayList.<init> ()V
      // 20: astore 6
      // 22: ldc2_w 4130151644457220703
      // 25: lload 3
      // 26: invokedynamic Í (JJ)I bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: bipush 0
      // 2c: istore 7
      // 2e: istore 5
      // 30: iload 7
      // 32: aload 2
      // 33: invokeinterface java/util/List.size ()I 1
      // 38: if_icmpge 9f
      // 3b: aload 2
      // 3c: iload 7
      // 3e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 43: checkcast a/WN
      // 46: astore 8
      // 48: iload 5
      // 4a: lload 3
      // 4b: lconst_0
      // 4c: lcmp
      // 4d: iflt 9c
      // 50: ifeq 9a
      // 53: aload 8
      // 55: ifnull 97
      // 58: goto 65
      // 5b: ldc2_w 4130205974374248554
      // 5e: lload 3
      // 5f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 6
      // 67: iload 7
      // 69: aload 8
      // 6b: invokeinterface a/WN.l ()[I 1
      // 70: bipush 2
      // 71: anewarray 4
      // 74: dup_x1
      // 75: swap
      // 76: bipush 1
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: invokestatic a/D8.J ([Ljava/lang/Object;)La/nk;
      // 84: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 89: pop
      // 8a: goto 97
      // 8d: ldc2_w 4130205974374248554
      // 90: lload 3
      // 91: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/D8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: iinc 7 1
      // 9a: iload 5
      // 9c: ifne 30
      // 9f: aload 6
      // a1: lload 3
      // a2: lconst_1
      // a3: lcmp
      // a4: iflt 43
      // a7: areturn
      // try (36 -> 44): 45 a/Pl
      // try (42 -> 69): 70 a/Pl
   }

   private static nk J(Object[] var0) {
      return new nk().F((Integer)var0[0]).m((int[])var0[1]);
   }

   static {
      a();
      long var0 = a ^ 117310520055446L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "g51õ\u0013s%\u0093¢ü»\u009b\u0081Àu¼Ôh×£pØ%\u0093";
      int var7 = "g51õ\u0013s%\u0093¢ü»\u009b\u0081Àu¼Ôh×£pØ%\u0093".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Àh+dn\u008a\u0093ëÉ§ìÔ\u0094\u00ad\u0004÷";
                  var7 = "Àh+dn\u008a\u0093ëÉ§ìÔ\u0094\u00ad\u0004÷".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11172;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/D8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/D8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 0;
         case 1 -> 22;
         case 2 -> 35;
         case 3 -> 62;
         case 4 -> 57;
         case 5 -> 25;
         case 6 -> 33;
         case 7 -> 26;
         case 8 -> 42;
         case 9 -> 11;
         case 10 -> 46;
         case 11 -> 54;
         case 12 -> 15;
         case 13 -> 38;
         case 14 -> 41;
         case 15 -> 45;
         case 16 -> 49;
         case 17 -> 5;
         case 18 -> 50;
         case 19 -> 56;
         case 20 -> 28;
         case 21 -> 16;
         case 22 -> 61;
         case 23 -> 48;
         case 24 -> 60;
         case 25 -> 58;
         case 26 -> 47;
         case 27 -> 17;
         case 28 -> 2;
         case 29 -> 6;
         case 30 -> 21;
         case 31 -> 39;
         case 32 -> 10;
         case 33 -> 34;
         case 34 -> 63;
         case 35 -> 40;
         case 36 -> 24;
         case 37 -> 31;
         case 38 -> 59;
         case 39 -> 37;
         case 40 -> 13;
         case 41 -> 12;
         case 42 -> 51;
         case 43 -> 55;
         case 44 -> 29;
         case 45 -> 43;
         case 46 -> 27;
         case 47 -> 53;
         case 48 -> 4;
         case 49 -> 7;
         case 50 -> 1;
         case 51 -> 20;
         case 52 -> 9;
         case 53 -> 52;
         case 54 -> 23;
         case 55 -> 3;
         case 56 -> 44;
         case 57 -> 19;
         case 58 -> 8;
         case 59 -> 36;
         case 60 -> 30;
         case 61 -> 18;
         case 62 -> 32;
         default -> 14;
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
      e[0] = "M_|/";
      e[1] = "Et;\u0001";
      e[2] = "o\u00190G";
      e[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      e[4] = "\u0018^\u000eN";
      e[5] = int.class;
      g[5] = "java/lang/Integer";
      e[6] = void.class;
      g[6] = "java/lang/Void";
      e[7] = "x{m\u0000\u0002$st|Oc*x\u007fx\u0015";
      e[8] = "F9\u0019\u001e\u0018n\u0018=Z`\u000e\u001eUe\u0013\u001cXnS4\u0005`\u001b%X\"]\u0010\u001dtN^";
      e[9] = "\u00144?9ce\u0015}%+\tL.}%oewW(&3d\u000f";
      e[10] = "\u0000\u0004D\u0007\u007f5\u0001M^\u0015\u0015\u000e:M^Qy'C\u0018]\rx_";
      e[11] = "3%\";9+2l8)S=\tl8m?9p9;1>A5>i8b\"f+c0S";
      e[12] = "fKiG_\t!Wo\u0006 \u0003_\u00163\fY\u00131I>\u000fCc";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, D8.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(511110580706001L, 0L);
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(511110580706001L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(511110580706001L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 222 && var8 != 's' && var8 != 163) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 205) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/D8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
