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
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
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

public class xe extends xn {
   static Map<UUID, List<vk>> G;
   static Set<Integer> N;
   private static final long c = odd.ie(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap g;
   private static final Map h = new HashMap(13);
   private static final long[] k;
   private static final ConcurrentMap q;
   private static final Map s;
   private static final long[] t;
   private static final ConcurrentMap u;
   private static final Map v;
   private static final Object[] C = new Object[56];
   private static final String[] E = new String[56];

   public xe() {
      long var1 = c ^ 100029823805654L;
      super(a<"z">(16410, 2498310860719900414L ^ var1), a<"z">(22162, 7559675330314391671L ^ var1));
      j<"Õ">(this, mJ.p, 5318272700888403564L, var1);
   }

   @Override
   protected List<mC> z(SI param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xe.c J
      // 003: ldc2_w 103604103339890
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 45527772088294
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 70955503661507
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -113853594886295074
      // 01b: lload 3
      // 01c: invokedynamic W (JJ)Ljava/lang/String; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 9
      // 023: iload 2
      // 024: dup
      // 025: istore 15
      // 027: aload 9
      // 029: ifnonnull 070
      // 02c: ifeq 053
      // 02f: goto 03c
      // 032: ldc2_w -113123680609353921
      // 035: lload 3
      // 036: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: iload 15
      // 03e: sipush 22339
      // 041: ldc2_w 7526506482316431294
      // 044: lload 3
      // 045: lxor
      // 046: invokedynamic w (IJ)I bsm=a/xe.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ixor
      // 04c: istore 16
      // 04e: aload 9
      // 050: ifnull 28d
      // 053: iload 15
      // 055: sipush 13191
      // 058: ldc2_w 6251371549385436027
      // 05b: lload 3
      // 05c: lxor
      // 05d: invokedynamic w (IJ)I bsm=a/xe.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ixor
      // 063: goto 070
      // 066: ldc2_w -113123680609353921
      // 069: lload 3
      // 06a: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: istore 16
      // 072: aload 9
      // 074: ifnull 28d
      // 077: new a/mC
      // 07a: dup
      // 07b: ldc2_w -113016490391174663
      // 07e: lload 3
      // 07f: invokedynamic W (JJ)La/ia; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w -114103845364676796
      // 087: lload 3
      // 088: invokedynamic Õ (Ljava/lang/Object;JJ)La/vW; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -113743733727369216
      // 090: lload 3
      // 091: invokedynamic Í (JJ)La/CNH; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w -113678357847692522
      // 099: lload 3
      // 09a: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: sipush 20475
      // 0a2: ldc2_w 3900663502445444793
      // 0a5: lload 3
      // 0a6: lxor
      // 0a7: invokedynamic z (IJ)Ljava/lang/String; bsm=a/xe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: invokespecial a/mC.<init> (La/Pg;Ljava/lang/String;)V
      // 0af: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 0b2: areturn
      // 0b3: ldc2_w -113123680609353921
      // 0b6: lload 3
      // 0b7: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 1
      // 0be: instanceof a/CEs
      // 0c1: dup
      // 0c2: aload 9
      // 0c4: ifnonnull 0ff
      // 0c7: istore 15
      // 0c9: ifeq 0e3
      // 0cc: iload 15
      // 0ce: sipush 4713
      // 0d1: ldc2_w 3603438713662638742
      // 0d4: lload 3
      // 0d5: lxor
      // 0d6: invokedynamic w (IJ)I bsm=a/xe.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ixor
      // 0dc: istore 16
      // 0de: aload 9
      // 0e0: ifnull 28d
      // 0e3: iload 15
      // 0e5: sipush 26771
      // 0e8: ldc2_w 2656000730943942765
      // 0eb: lload 3
      // 0ec: lxor
      // 0ed: invokedynamic w (IJ)I bsm=a/xe.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: goto 0ff
      // 0f5: ldc2_w -113123680609353921
      // 0f8: lload 3
      // 0f9: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: ixor
      // 100: istore 16
      // 102: aload 9
      // 104: ifnull 28d
      // 107: aload 1
      // 108: checkcast a/CEs
      // 10b: astore 10
      // 10d: aload 9
      // 10f: ifnull 120
      // 112: invokestatic java/util/List.of ()Ljava/util/List;
      // 115: areturn
      // 116: ldc2_w -113123680609353921
      // 119: lload 3
      // 11a: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: getstatic a/xe.G Ljava/util/Map;
      // 123: aload 10
      // 125: ldc2_w -112896831780935162
      // 128: lload 3
      // 129: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 133: checkcast java/util/List
      // 136: astore 11
      // 138: aload 11
      // 13a: aload 9
      // 13c: ifnonnull 188
      // 13f: ifnull 178
      // 142: goto 14f
      // 145: ldc2_w -113123680609353921
      // 148: lload 3
      // 149: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: aload 11
      // 151: aload 9
      // 153: ifnonnull 1bc
      // 156: goto 163
      // 159: ldc2_w -113123680609353921
      // 15c: lload 3
      // 15d: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: invokeinterface java/util/List.isEmpty ()Z 1
      // 168: ifeq 189
      // 16b: goto 178
      // 16e: ldc2_w -113123680609353921
      // 171: lload 3
      // 172: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: invokestatic java/util/List.of ()Ljava/util/List;
      // 17b: goto 188
      // 17e: ldc2_w -113123680609353921
      // 181: lload 3
      // 182: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: areturn
      // 189: aload 11
      // 18b: lload 5
      // 18d: bipush 2
      // 18e: anewarray 166
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 1
      // 198: swap
      // 199: aastore
      // 19a: dup_x1
      // 19b: swap
      // 19c: bipush 0
      // 19d: swap
      // 19e: aastore
      // 19f: ldc2_w -114219190852453550
      // 1a2: lload 3
      // 1a3: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 9
      // 1aa: ifnonnull 1e5
      // 1ad: aload 11
      // 1af: goto 1bc
      // 1b2: ldc2_w -113123680609353921
      // 1b5: lload 3
      // 1b6: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: invokeinterface java/util/List.isEmpty ()Z 1
      // 1c1: ifeq 1e9
      // 1c4: getstatic a/xe.G Ljava/util/Map;
      // 1c7: aload 10
      // 1c9: ldc2_w -112896831780935162
      // 1cc: lload 3
      // 1cd: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1d7: pop
      // 1d8: goto 1e5
      // 1db: ldc2_w -113123680609353921
      // 1de: lload 3
      // 1df: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: invokestatic java/util/List.of ()Ljava/util/List;
      // 1e8: areturn
      // 1e9: new java/util/ArrayList
      // 1ec: dup
      // 1ed: invokespecial java/util/ArrayList.<init> ()V
      // 1f0: astore 12
      // 1f2: aload 11
      // 1f4: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1f9: astore 13
      // 1fb: aload 13
      // 1fd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 202: ifeq 28a
      // 205: aload 13
      // 207: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 20c: checkcast a/vk
      // 20f: astore 14
      // 211: aload 12
      // 213: aload 9
      // 215: ifnonnull 28c
      // 218: new a/mC
      // 21b: dup
      // 21c: ldc2_w -113016490391174663
      // 21f: lload 3
      // 220: invokedynamic W (JJ)La/ia; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc2_w -114103845364676796
      // 228: lload 3
      // 229: invokedynamic Õ (Ljava/lang/Object;JJ)La/vW; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: aload 14
      // 230: ldc2_w -112602350793878616
      // 233: lload 3
      // 234: invokedynamic Õ (Ljava/lang/Object;JJ)La/CNH; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w -113678357847692522
      // 23c: lload 3
      // 23d: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: aload 0
      // 243: aload 14
      // 245: ldc2_w -114031430614547889
      // 248: lload 3
      // 249: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: lload 7
      // 250: bipush 2
      // 251: anewarray 166
      // 254: dup_x2
      // 255: dup_x2
      // 256: pop
      // 257: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25a: bipush 1
      // 25b: swap
      // 25c: aastore
      // 25d: dup_x2
      // 25e: dup_x2
      // 25f: pop
      // 260: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 263: bipush 0
      // 264: swap
      // 265: aastore
      // 266: ldc2_w -112685599316382054
      // 269: lload 3
      // 26a: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: invokespecial a/mC.<init> (La/Pg;Ljava/lang/String;)V
      // 272: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 277: pop
      // 278: aload 9
      // 27a: ifnull 1fb
      // 27d: goto 28a
      // 280: ldc2_w -113123680609353921
      // 283: lload 3
      // 284: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: aload 12
      // 28c: areturn
      // 28d: iload 16
      // 28f: iload 15
      // 291: ixor
      // 292: sipush 13191
      // 295: ldc2_w 6251371549385436027
      // 298: lload 3
      // 299: lxor
      // 29a: invokedynamic w (IJ)I bsm=a/xe.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ixor
      // 2a0: tableswitch 32 0 3 -483 -398 -409 -553
      // 2c0: aconst_null
      // 2c1: athrow
      // try (21 -> 24): 25 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (52 -> 76): 76 a/Pl
      // try (95 -> 103): 104 a/Pl
      // try (115 -> 119): 119 a/Pl
      // try (131 -> 135): 136 a/Pl
      // try (134 -> 143): 144 a/Pl
      // try (140 -> 150): 151 a/Pl
      // try (148 -> 156): 157 a/Pl
      // try (162 -> 184): 185 a/Pl
      // try (189 -> 198): 199 a/Pl
      // try (219 -> 267): 268 a/Pl
   }

   public static void l(vx param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xe.c J
      // 003: ldc2_w 31270233098206
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 66534348845611
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -1817272231479039630
      // 013: lload 1
      // 014: invokedynamic W (JJ)Ljava/lang/String; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: ldc2_w -1818595583547228019
      // 01e: lload 1
      // 01f: invokedynamic Í (JJ)La/mx; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w -1819063155391653398
      // 027: lload 1
      // 028: invokedynamic Õ (Ljava/lang/Object;JJ)La/CE2; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ifnull 065
      // 030: aload 0
      // 031: aload 5
      // 033: ifnonnull 071
      // 036: goto 043
      // 039: ldc2_w -1818793622292912237
      // 03c: lload 1
      // 03d: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: ldc2_w -1817377770561785432
      // 046: lload 1
      // 047: invokedynamic Õ (Ljava/lang/Object;JJ)La/Do; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ldc2_w -1819397674193377524
      // 04f: lload 1
      // 050: invokedynamic Í (JJ)La/Do; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: if_acmpeq 070
      // 058: goto 065
      // 05b: ldc2_w -1818793622292912237
      // 05e: lload 1
      // 05f: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: return
      // 066: ldc2_w -1818793622292912237
      // 069: lload 1
      // 06a: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 0
      // 071: ldc2_w -1818595583547228019
      // 074: lload 1
      // 075: invokedynamic Í (JJ)La/mx; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w -1819063155391653398
      // 07d: lload 1
      // 07e: invokedynamic Õ (Ljava/lang/Object;JJ)La/CE2; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w -1819107393654539087
      // 086: lload 1
      // 087: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/SI; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: astore 6
      // 08e: aload 6
      // 090: aload 5
      // 092: ifnonnull 0b7
      // 095: instanceof a/CEs
      // 098: ifeq 10d
      // 09b: goto 0a8
      // 09e: ldc2_w -1818793622292912237
      // 0a1: lload 1
      // 0a2: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 6
      // 0aa: goto 0b7
      // 0ad: ldc2_w -1818793622292912237
      // 0b0: lload 1
      // 0b1: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: checkcast a/CEs
      // 0ba: astore 7
      // 0bc: sipush 7638
      // 0bf: ldc2_w 5897804313012481941
      // 0c2: lload 1
      // 0c3: lxor
      // 0c4: invokedynamic l (IJ)J bsm=a/xe.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: lstore 8
      // 0cb: aload 7
      // 0cd: ldc2_w -1818703663597997398
      // 0d0: lload 1
      // 0d1: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: lload 3
      // 0d7: dup2_x1
      // 0d8: pop2
      // 0d9: ldc2_w -1817302608866119508
      // 0dc: lload 1
      // 0dd: invokedynamic Í (JJ)La/CNH; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: lload 8
      // 0e4: bipush 4
      // 0e5: anewarray 166
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 3
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 2
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: bipush 1
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: ldc2_w -1817480817133804690
      // 107: lload 1
      // 108: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: return
      // try (14 -> 24): 25 a/Pl
      // try (21 -> 36): 37 a/Pl
      // try (29 -> 42): 42 a/Pl
      // try (57 -> 62): 63 a/Pl
      // try (60 -> 68): 69 a/Pl
   }

   public static void a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xe.c J
      // 003: ldc2_w 118961967277346
      // 006: lxor
      // 007: lstore 0
      // 008: lload 0
      // 009: dup2
      // 00a: ldc2_w 84397899747543
      // 00d: lxor
      // 00e: lstore 2
      // 00f: pop2
      // 010: ldc2_w 305031781146250126
      // 013: lload 0
      // 014: invokedynamic W (JJ)Ljava/lang/String; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 4
      // 01b: ldc2_w 306100407564575345
      // 01e: lload 0
      // 01f: invokedynamic Í (JJ)La/mx; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w 305422288290773782
      // 027: lload 0
      // 028: invokedynamic Õ (Ljava/lang/Object;JJ)La/CE2; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ifnonnull 03b
      // 030: return
      // 031: ldc2_w 305726455484237167
      // 034: lload 0
      // 035: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: new java/util/HashSet
      // 03e: dup
      // 03f: invokespecial java/util/HashSet.<init> ()V
      // 042: astore 5
      // 044: ldc2_w 306100407564575345
      // 047: lload 0
      // 048: invokedynamic Í (JJ)La/mx; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 305422288290773782
      // 050: lload 0
      // 051: invokedynamic Õ (Ljava/lang/Object;JJ)La/CE2; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w 305878635219178623
      // 059: lload 0
      // 05a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 064: astore 6
      // 066: aload 6
      // 068: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06d: ifeq 1a5
      // 070: aload 6
      // 072: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 077: checkcast a/SI
      // 07a: astore 7
      // 07c: aload 4
      // 07e: ifnonnull 1b0
      // 081: aload 7
      // 083: aload 4
      // 085: ifnonnull 0aa
      // 088: goto 095
      // 08b: ldc2_w 305726455484237167
      // 08e: lload 0
      // 08f: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: instanceof a/ff
      // 098: ifeq 066
      // 09b: goto 0a8
      // 09e: ldc2_w 305726455484237167
      // 0a1: lload 0
      // 0a2: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 7
      // 0aa: checkcast a/ff
      // 0ad: astore 8
      // 0af: aload 8
      // 0b1: aload 4
      // 0b3: ifnonnull 0ec
      // 0b6: ldc2_w 305672845158165977
      // 0b9: lload 0
      // 0ba: invokedynamic Õ (Ljava/lang/Object;JJ)La/CND; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w 305362050327150488
      // 0c2: lload 0
      // 0c3: invokedynamic Í (JJ)La/CND; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: if_acmpeq 0ea
      // 0cb: goto 0d8
      // 0ce: ldc2_w 305726455484237167
      // 0d1: lload 0
      // 0d2: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 4
      // 0da: ifnull 066
      // 0dd: goto 0ea
      // 0e0: ldc2_w 305726455484237167
      // 0e3: lload 0
      // 0e4: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 8
      // 0ec: ldc2_w 305286809879651580
      // 0ef: lload 0
      // 0f0: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: istore 9
      // 0f7: aload 5
      // 0f9: iload 9
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 103: pop
      // 104: getstatic a/xe.N Ljava/util/Set;
      // 107: iload 9
      // 109: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10c: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 111: ifeq 1a0
      // 114: aload 8
      // 116: ldc2_w 305596448591868098
      // 119: lload 0
      // 11a: invokedynamic Õ (Ljava/lang/Object;JJ)La/SI; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: astore 11
      // 121: aload 11
      // 123: aload 4
      // 125: ifnonnull 14a
      // 128: instanceof a/CEs
      // 12b: ifeq 1a0
      // 12e: goto 13b
      // 131: ldc2_w 305726455484237167
      // 134: lload 0
      // 135: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 11
      // 13d: goto 14a
      // 140: ldc2_w 305726455484237167
      // 143: lload 0
      // 144: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: checkcast a/CEs
      // 14d: astore 10
      // 14f: sipush 15795
      // 152: ldc2_w 5983075547076029709
      // 155: lload 0
      // 156: lxor
      // 157: invokedynamic l (IJ)J bsm=a/xe.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: lstore 11
      // 15e: aload 10
      // 160: ldc2_w 305922506980970582
      // 163: lload 0
      // 164: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: lload 2
      // 16a: dup2_x1
      // 16b: pop2
      // 16c: ldc2_w 306002169791063786
      // 16f: lload 0
      // 170: invokedynamic Í (JJ)La/CNH; bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: lload 11
      // 177: bipush 4
      // 178: anewarray 166
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 3
      // 182: swap
      // 183: aastore
      // 184: dup_x1
      // 185: swap
      // 186: bipush 2
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 1
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x2
      // 18f: dup_x2
      // 190: pop
      // 191: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 194: bipush 0
      // 195: swap
      // 196: aastore
      // 197: ldc2_w 304963374696415634
      // 19a: lload 0
      // 19b: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/xe.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: aload 4
      // 1a2: ifnull 066
      // 1a5: getstatic a/xe.N Ljava/util/Set;
      // 1a8: aload 5
      // 1aa: invokeinterface java/util/Set.retainAll (Ljava/util/Collection;)Z 2
      // 1af: pop
      // 1b0: return
      // try (14 -> 22): 22 a/Pl
      // try (48 -> 53): 54 a/Pl
      // try (50 -> 60): 61 a/Pl
      // try (68 -> 78): 79 a/Pl
      // try (71 -> 85): 86 a/Pl
      // try (110 -> 115): 116 a/Pl
      // try (113 -> 121): 122 a/Pl
   }

   public static void M() {
      G.clear();
      N.clear();
   }

   private static void N(Object[] var0) {
      UUID var3 = (UUID)var0[1];
      CNH var4 = (CNH)var0[2];
      long var5 = (Long)var0[0];
      var5 = c ^ var5;
      long var7 = var5 ^ 108201401770256L;
      List var9 = G.computeIfAbsent(var3, var0x -> new ArrayList<>());
      var9.removeIf(var3x -> {
         var7 = c ^ var7;

         try {
            if (j<"Õ">(var3x, 8500799808708876351L, var7) == var4) {
               return true;
            }
         } catch (Pl var4x) {
            throw j<"W">(var4x, 8500832633274217640L, var7);
         }

         return false;
      });
      var9.add(new vk(var4, System.currentTimeMillis(), (Long)var0[3]));
   }

   private static void I(Object[] var0) {
      long var1 = (Long)var0[1];
      List var3 = (List)var0[0];
      var1 = c ^ var1;
      int var4 = (int)((var1 ^ 80844547177385L) >>> 56);
      long var5 = (var1 ^ 80844547177385L) << 8 >>> 8;
      var3.removeIf(var3x -> {
         long var4x = ((long)var0x << 56 | var5 << 8 >>> 8) ^ c;
         String var6 = j<"W">(154496971955785105L, var4x);

         try {
            long var8;
            int var10000 = (var8 = j<"Õ">(var3x, 154672611901013504L, var4x) - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            if (var6 != null) {
               return (boolean)var10000;
            }

            if (var10000 <= 0) {
               return true;
            }
         } catch (Pl var7x) {
            throw j<"W">(var7x, 153538500769268592L, var4x);
         }

         return false;
      });
   }

   private String Y(Object[] var1) {
      long var4 = (Long)var1[1];
      var4 = c ^ var4;
      return String.format(Locale.US, a<"z">(8275, 5726500364673155526L ^ var4), (float)Math.max(0L, (Long)var1[0]) / 1000.0F);
   }

   static {
      i();
      long var22 = c ^ 26170796617237L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[4];
      int var29 = 0;
      String var28 = "Éå%\\\u008dñQFé¹E\u0006 \u0001\u0003g!\u0015\u008b¬\u0094ù\u009fý\u0018nã¸ë#ýþüûØæ\u0098\u009c~nLÎÕ&o|M\u0087÷";
      int var30 = "Éå%\\\u008dñQFé¹E\u0006 \u0001\u0003g!\u0015\u008b¬\u0094ù\u009fý\u0018nã¸ë#ýþüûØæ\u0098\u009c~nLÎÕ&o|M\u0087÷".length();
      char var27 = 24;
      int var35 = -1;

      label72:
      while (true) {
         String var36 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = a(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     d = var31;
                     g = new ConcurrentHashMap();
                     s = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[4];
                     int var14 = 0;
                     String var15 = "dq\u009f_\u0087Ü\u0093\u0014\u0016\u00ad\u0092ðÈñO ";
                     int var16 = "dq\u009f_\u0087Ü\u0093\u0014\u0016\u00ad\u0092ðÈñO ".length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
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
                           long var62 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    k = var17;
                                    q = new ConcurrentHashMap();
                                    v = new HashMap(13);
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
                                    String var4 = "5\u0085Ëzüâ²=\u009e\u0085ý\u00965\u0006{\u0089";
                                    int var5 = "5\u0085Ëzüâ²=\u009e\u0085ý\u00965\u0006{\u0089".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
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
                                       var62 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    t = var6;
                                    u = new ConcurrentHashMap();
                                    G = new HashMap<>();
                                    N = new HashSet<>();
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = " ¢\u0097S²ù\u00ad½ò \u00830\u009b,Åí";
                                 var16 = " ¢\u0097S²ù\u00ad½ò \u00830\u009b,Åí".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "´û)\u0089V@¤/\u007f,ª\u008b3E÷ø\u0010\u009e\u0093G·3\u0015ÛD\u0099Ø\u0017íÏ6[\u001c";
                  var30 = "´û)\u0089V@¤/\u007f,ª\u008b3E÷ø\u0010\u009e\u0093G·3\u0015ÛD\u0099Ø\u0017íÏ6[\u001c".length();
                  var27 = 16;
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20263;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = g.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])h.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/xe", var11);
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
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = g.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/xe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26267;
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
      long var5 = k[var3];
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
      Object[] var9 = (Object[])s.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            s.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/xe", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = q.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/xe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21640;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = u.get(var14);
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
      long var5 = t[var3];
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
      Object[] var9 = (Object[])v.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            v.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/xe", var15);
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
      var10000 = u.putIfAbsent(var14, var17);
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

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/xe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (E[var4] != null) {
         return var4;
      }

      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 30;
         case 2 -> 42;
         case 3 -> 48;
         case 4 -> 1;
         case 5 -> 46;
         case 6 -> 60;
         case 7 -> 45;
         case 8 -> 11;
         case 9 -> 41;
         case 10 -> 43;
         case 11 -> 51;
         case 12 -> 0;
         case 13 -> 34;
         case 14 -> 57;
         case 15 -> 33;
         case 16 -> 18;
         case 17 -> 10;
         case 18 -> 5;
         case 19 -> 50;
         case 20 -> 9;
         case 21 -> 37;
         case 22 -> 24;
         case 23 -> 7;
         case 24 -> 63;
         case 25 -> 3;
         case 26 -> 8;
         case 27 -> 19;
         case 28 -> 52;
         case 29 -> 56;
         case 30 -> 39;
         case 31 -> 54;
         case 32 -> 31;
         case 33 -> 32;
         case 34 -> 25;
         case 35 -> 12;
         case 36 -> 61;
         case 37 -> 6;
         case 38 -> 38;
         case 39 -> 53;
         case 40 -> 55;
         case 41 -> 14;
         case 42 -> 62;
         case 43 -> 28;
         case 44 -> 23;
         case 45 -> 21;
         case 46 -> 17;
         case 47 -> 59;
         case 48 -> 35;
         case 49 -> 15;
         case 50 -> 22;
         case 51 -> 40;
         case 52 -> 29;
         case 53 -> 20;
         case 54 -> 16;
         case 55 -> 2;
         case 56 -> 27;
         case 57 -> 4;
         case 58 -> 44;
         case 59 -> 49;
         case 60 -> 26;
         case 61 -> 47;
         case 62 -> 36;
         default -> 13;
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

      E[var4] = new String(var13);
      return var4;
   }

   private static void i() {
      C[0] = "=\u001a=<";
      C[1] = "Z6\t\u001f$";
      C[2] = "|wj6";
      C[3] = "i\u0001\u0014\u0002";
      C[4] = "J\u0011>_\u0006";
      C[5] = ":#BH`u1,S\u0007\u001dm\"+ZN";
      C[6] = long.class;
      E[6] = "java/lang/Long";
      C[7] = "nR\u0002:[%\u001br\t5Jjz|\u0002>N0\u000e";
      C[8] = "q^;1";
      C[9] = "?\u0001R\u0010\u007f";
      C[10] = "]F-y$-CN76_\r~c";
      C[11] = "F_|^";
      C[12] = "\u0018l%\u0012";
      C[13] = "RN\u0002\\";
      C[14] = "PO\u001bp\u001di%o\u0010\u007f\f&Da\u001bt\b|0";
      C[15] = void.class;
      E[15] = "java/lang/Void";
      C[16] = "7\u001fqC";
      C[17] = "{_\u007f\u001e";
      C[18] = "\u007f~\"_v";
      C[19] = "\u0003\t^\u000e%[\b\u0006OABC\f\u001aI\rgR";
      C[20] = "]Y\u001cR";
      C[21] = "\u0018Jd!C";
      C[22] = "TS,\u0002";
      C[23] = ".4D\u0001";
      C[24] = int.class;
      E[24] = "java/lang/Integer";
      C[25] = "UstALx S\u007fN]7A]tEYm5";
      C[26] = "b\u001fR.";
      C[27] = "\u0002/\u001ck";
      C[28] = "\u000b0RT";
      C[29] = "%\u001aoC";
      C[30] = "\u0001R\u0000E";
      C[31] = "nu,\u001b\u0015tez=Ttznq9\u000e";
      C[32] = "9+\n>\u0011vmy\u001d\u007f*PS{] S$is\f?N";
      C[33] = "j\u0018xRP[0P;](T[\u0018|\u0005VW<G6]E";
      C[34] = "^o\rJ&\rVl\u0001r\u001e@;m_\u00142W\\2\u0015L!0";
      C[35] = "s@0\u000e\u001b!vSo\nx\u0015J].\\\u0015u0[jH\u0018DqOnL\u0003-5L5\u000fx";
      C[36] = ".\"E{$]}!J}N+\u0010%\u001d\u007f+\u0007 v\u001ep-m";
      C[37] = "Kfoq\u0010<Nu0us0r!:-\fb\u0017tfvMYH*j3H<\u001dv1rs";
      C[38] = "\u0005\u0007`\u0014mu]\u00068\u001b\u0004,;Dc\u000fa1\u000b\u0012(\u000f{M";
      C[39] = "^j1\u0007hRN\u007f%F\u0019V5ak\t}^Pqc\u0015t1";
      C[40] = "=Bl\u0000u5 \u0002 \u001f\u001b8\\\u0018%^u(e\u0013`TpQ2\u0006m\u0001j3#\u0011v\u0005\u001b";
      C[41] = "\tfeMC,\u00017zPstb3l^\fg\u0001#yJM\u0016";
      C[42] = "/(\u0006]Yzy.E\u0006<,B|\u0001\\\u0000:#{\b\u0007\u0005G";
      C[43] = ",S4\u00047SzUw_R1A\u00046N=\u001f#\u0015!U9n";
      C[44] = "9l^\u001cU\\$+[\fip[vC\u0014\u0004\u0011*k\u0004\u0011\u0014";
      C[45] = "$\fRXJX*\u0000N\t/(\u001bH\u0015\u0000Q\u0001|\u0017_XBf+\u001cS\u0003\u0013\u0017b\u0011\u001c\\/";
      C[46] = "\u001f9(;\u0000\u0017I~#~1\u0015pl<|\r\u0004\u0011k5'\b";
      C[47] = "6Kj\r}/`M)V\u0018J[\u001dm\nx{+\u0003x\n \u0012";
      C[48] = "\u0012VZ<\u0006j\u0017E\u00058eI+KDn\b>QM\u0000z\u0005\u000fBK\u000f:\u001d0OQ\u000e`e";
      C[49] = "ntZ:M\fs4\u0016%#\u0015\u000f.S1NT~3\u00144^h";
      C[50] = "i|UH\u0005S34\u0016G}}\u0001EPA\u001bF?\"\u000f\u000bCU";
      C[51] = "H\u0001BT']\u0014\f\u0004O\u0018hsWL\u0010gY\u001a\u0013OK$\"";
      C[52] = "\u0010W\u001c14\u0012\u0015DC5W;)I\u001co(\u0016ET\u0018m4wM\u001aIt.\u0018CA\u00055W";
      C[53] = "WU\u0013q=lRFLu^HnH\r#38\u0014NI7>\t\u0007HFw&6\nRG-^";
      C[54] = "\t81\u007f\b/\u0001;=G\u001dJl?=v\u0003/Pr0)\u0005\u0012";
      C[55] = "\u0011r3\u0017\u0000+Bq<\u0011jY/t/\rT~\u0011z#\u0011\u0005\u001b";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = C[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(E[var4], false, xe.class.getClassLoader());
            C[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            C[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  C[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(2227077995148228L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            C[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(2227077995148228L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  C[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(2227077995148228L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 'w' && var8 != 205 && var8 != 253) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)C[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)C[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite j(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/xe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
