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
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class R5 {
   private final CE4 v;
   private final II h;
   private final Uj F;
   private final CFF j;
   private int r;
   private final List<N3<?>> V;
   private final double[] z;
   private boolean o;
   private static String[] d;
   private static final long a = odd.JT(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[66];
   private static final String[] e = new String[66];

   private R5(Pe var1, long var2, CE4 var4, II var5) {
      var2 = a ^ var2;
      super();
      this.j = new CFF();
      this.V = new ArrayList<>();
      this.z = new double[3];
      this.v = Objects.requireNonNull(var4, null);
      this.h = Objects.requireNonNull(var5, null);
      this.F = a<"Ð">(a<"Ð">(var1, -157383468596277079L, var2), -158747403794159467L, var2);
   }

   public static R5 L(Pe var0, CE4 var1, II var2) {
      long var3 = a ^ 126138170847100L;
      long var5 = var3 ^ 3851767534240L;
      return new R5(Objects.requireNonNull(var0, null), var5, var1, var2);
   }

   public <M> N3<M> K(gM param1, Class<M> param2, jR param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/R5.a J
      // 003: ldc2_w 59027342052723
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 2507678880430
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 6602146717194
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 40527880097044
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w -7845122077213156777
      // 024: lload 4
      // 026: invokedynamic â (JJ)[Ljava/lang/String; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: lload 8
      // 02e: bipush 1
      // 02f: anewarray 4
      // 032: dup_x2
      // 033: dup_x2
      // 034: pop
      // 035: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 038: bipush 0
      // 039: swap
      // 03a: aastore
      // 03b: ldc2_w -7843366391860182154
      // 03e: lload 4
      // 040: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 12
      // 047: aload 1
      // 048: ldc2_w -7843945390948698885
      // 04b: lload 4
      // 04d: invokedynamic Ð (Ljava/lang/Object;JJ)La/PC; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 13
      // 054: aload 13
      // 056: aload 12
      // 058: ifnonnull 06e
      // 05b: ifnull 07c
      // 05e: goto 06c
      // 061: ldc2_w -7844305278130110229
      // 064: lload 4
      // 066: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 13
      // 06e: ldc2_w -7844787707116556773
      // 071: lload 4
      // 073: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 2
      // 079: if_acmpeq 0c8
      // 07c: new java/lang/IllegalArgumentException
      // 07f: dup
      // 080: aload 1
      // 081: ldc2_w -7844870804291898886
      // 084: lload 4
      // 086: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 13
      // 08d: ifnonnull 0ad
      // 090: goto 09e
      // 093: ldc2_w -7844305278130110229
      // 096: lload 4
      // 098: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aconst_null
      // 09f: goto 0bc
      // 0a2: ldc2_w -7844305278130110229
      // 0a5: lload 4
      // 0a7: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 13
      // 0af: ldc2_w -7844787707116556773
      // 0b2: lload 4
      // 0b4: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 0bc: aload 2
      // 0bd: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 0c0: pop
      // 0c1: pop
      // 0c2: pop
      // 0c3: aconst_null
      // 0c4: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0c7: athrow
      // 0c8: aload 1
      // 0c9: lload 6
      // 0cb: bipush 1
      // 0cc: anewarray 4
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: ldc2_w -7843678810837537316
      // 0db: lload 4
      // 0dd: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: new a/N3
      // 0e5: dup
      // 0e6: aload 0
      // 0e7: aload 1
      // 0e8: aload 13
      // 0ea: aload 3
      // 0eb: aconst_null
      // 0ec: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0ef: lload 10
      // 0f1: dup2_x1
      // 0f2: pop2
      // 0f3: checkcast a/jR
      // 0f6: invokespecial a/N3.<init> (La/R5;La/gM;La/PC;JLa/jR;)V
      // 0f9: astore 14
      // 0fb: aload 0
      // 0fc: getfield a/R5.V Ljava/util/List;
      // 0ff: aload 14
      // 101: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 106: pop
      // 107: aload 14
      // 109: areturn
      // try (41 -> 45): 46 java/lang/IllegalArgumentException
      // try (51 -> 64): 65 java/lang/IllegalArgumentException
      // try (56 -> 71): 71 java/lang/IllegalArgumentException
   }

   public void M(sl var1, double var2, double var4, double var6) {
      long var8 = a ^ 110059598643022L;
      String[] var10000 = a<"â">(2386299494890481770L, var8);
      int var11 = 0;
      String[] var10 = var10000;

      while (var11 < this.V.size()) {
         N3 var12 = this.V.get(var11);

         label45: {
            label53: {
               try {
                  if (var10 != null) {
                     break label45;
                  }

                  if (!a<"F">(var12, 2385252509595392728L, var8)) {
                     break label53;
                  }
               } catch (IllegalArgumentException var16) {
                  throw a<"â">(var16, 2386411233215771350L, var8);
               }

               int var13 = 0;

               while (var13 < a<"F">(var12, 2385385805319503915L, var8).size()) {
                  l0 var14 = (l0)a<"F">(var12, 2385385805319503915L, var8).get(var13);

                  try {
                     if (var10 != null) {
                        break label45;
                     }

                     a<"Ð">(
                        this.h,
                        a<"F">(var14, 2385962819586075732L, var8),
                        a<"Ð">(
                           var1,
                           var2,
                           var4,
                           var6,
                           a<"F">(var14, 2385077131456206709L, var8),
                           a<"F">(var14, 2385299552652765583L, var8),
                           a<"F">(var14, 2385130376822791159L, var8),
                           2386114388652073383L,
                           var8
                        ),
                        2385919910690206910L,
                        var8
                     );
                     var13++;
                     if (var10 != null) {
                        break;
                     }
                  } catch (IllegalArgumentException var15) {
                     throw a<"â">(var15, 2386411233215771350L, var8);
                  }
               }
            }

            var11++;
         }

         if (var10 != null) {
            break;
         }
      }
   }

   public void K(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/R5.a J
      // 003: ldc2_w 15007793319132
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 12165855416654
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 5949183640068119544
      // 014: lload 2
      // 015: invokedynamic â (JJ)[Ljava/lang/String; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: bipush 0
      // 01b: istore 7
      // 01d: astore 6
      // 01f: iload 7
      // 021: aload 0
      // 022: getfield a/R5.V Ljava/util/List;
      // 025: invokeinterface java/util/List.size ()I 1
      // 02a: if_icmpge 15c
      // 02d: aload 0
      // 02e: getfield a/R5.V Ljava/util/List;
      // 031: iload 7
      // 033: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 038: checkcast a/N3
      // 03b: astore 8
      // 03d: aload 8
      // 03f: ldc2_w 5948324222255643123
      // 042: lload 2
      // 043: invokedynamic F (Ljava/lang/Object;JJ)La/I6; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 9
      // 04a: aload 9
      // 04c: ifnonnull 054
      // 04f: aload 6
      // 051: ifnull 154
      // 054: bipush 0
      // 055: istore 10
      // 057: iload 10
      // 059: aload 8
      // 05b: ldc2_w 5947283129678132153
      // 05e: lload 2
      // 05f: invokedynamic F (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: invokeinterface java/util/List.size ()I 1
      // 069: if_icmpge 154
      // 06c: aload 8
      // 06e: ldc2_w 5947283129678132153
      // 071: lload 2
      // 072: invokedynamic F (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: iload 10
      // 079: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 07e: aload 6
      // 080: ifnonnull 038
      // 083: checkcast a/l0
      // 086: astore 11
      // 088: aload 6
      // 08a: ifnonnull 14f
      // 08d: aload 11
      // 08f: lload 4
      // 091: bipush 1
      // 092: anewarray 4
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: ldc2_w 5949186071849436782
      // 0a1: lload 2
      // 0a2: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ifne 14c
      // 0aa: goto 0b7
      // 0ad: ldc2_w 5948223628589171012
      // 0b0: lload 2
      // 0b1: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 9
      // 0b9: aload 11
      // 0bb: ldc2_w 5947811670788482491
      // 0be: lload 2
      // 0bf: invokedynamic F (Ljava/lang/Object;JJ)J bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: fload 1
      // 0c5: aload 0
      // 0c6: getfield a/R5.z [D
      // 0c9: ldc2_w 5947980012629815800
      // 0cc: lload 2
      // 0cd: invokedynamic Ð (Ljava/lang/Object;JFLjava/lang/Object;JJ)Z bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ifeq 14c
      // 0d5: goto 0e2
      // 0d8: ldc2_w 5948223628589171012
      // 0db: lload 2
      // 0dc: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 11
      // 0e4: aload 0
      // 0e5: getfield a/R5.z [D
      // 0e8: bipush 0
      // 0e9: daload
      // 0ea: ldc2_w 5947872733192627431
      // 0ed: lload 2
      // 0ee: invokedynamic Ì (Ljava/lang/Object;DJJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 11
      // 0f5: aload 0
      // 0f6: getfield a/R5.z [D
      // 0f9: bipush 1
      // 0fa: daload
      // 0fb: ldc2_w 5947039529007536669
      // 0fe: lload 2
      // 0ff: invokedynamic Ì (Ljava/lang/Object;DJJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 11
      // 106: aload 0
      // 107: getfield a/R5.z [D
      // 10a: bipush 2
      // 10b: daload
      // 10c: ldc2_w 5948066328135034981
      // 10f: lload 2
      // 110: invokedynamic Ì (Ljava/lang/Object;DJJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 0
      // 116: getfield a/R5.h La/II;
      // 119: aload 11
      // 11b: ldc2_w 5948917783134789574
      // 11e: lload 2
      // 11f: invokedynamic F (Ljava/lang/Object;JJ)La/I8; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 0
      // 125: getfield a/R5.z [D
      // 128: bipush 0
      // 129: daload
      // 12a: aload 0
      // 12b: getfield a/R5.z [D
      // 12e: bipush 1
      // 12f: daload
      // 130: aload 0
      // 131: getfield a/R5.z [D
      // 134: bipush 2
      // 135: daload
      // 136: ldc2_w 5947700870878374714
      // 139: lload 2
      // 13a: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: goto 14c
      // 142: ldc2_w 5948223628589171012
      // 145: lload 2
      // 146: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: iinc 10 1
      // 14f: aload 6
      // 151: ifnull 057
      // 154: iinc 7 1
      // 157: aload 6
      // 159: ifnull 01f
      // 15c: return
      // try (55 -> 72): 73 java/lang/IllegalArgumentException
      // try (57 -> 89): 90 java/lang/IllegalArgumentException
      // try (77 -> 139): 140 java/lang/IllegalArgumentException
   }

   public void a() {
      long var1 = a ^ 44083873058370L;
      long var3 = var1 ^ 60746081645050L;
      String[] var10000 = a<"â">(-3453809296427722394L, var1);
      int var6 = 0;
      String[] var5 = var10000;

      while (var6 < this.V.size()) {
         a<"Ð">(this.V.get(var6), new Object[]{var3}, -3453972872757387226L, var1);
         var6++;
         if (var5 != null) {
            break;
         }
      }
   }

   public void s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/R5.a J
      // 03: ldc2_w 65428708921832
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 113548788839557
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -3478035483779938612
      // 13: lload 1
      // 14: invokedynamic â (JJ)[Ljava/lang/String; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnonnull 6d
      // 21: getfield a/R5.o Z
      // 24: ifeq 3f
      // 27: goto 34
      // 2a: ldc2_w -3478921003606729616
      // 2d: lload 1
      // 2e: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: return
      // 35: ldc2_w -3478921003606729616
      // 38: lload 1
      // 39: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: getstatic a/R5.b J
      // 43: l2i
      // 44: putfield a/R5.o Z
      // 47: aload 0
      // 48: ldc2_w -3479007337925215745
      // 4b: lload 1
      // 4c: invokedynamic Ð (Ljava/lang/Object;JJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: getfield a/R5.j La/CFF;
      // 55: lload 3
      // 56: bipush 1
      // 57: anewarray 4
      // 5a: dup_x2
      // 5b: dup_x2
      // 5c: pop
      // 5d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 60: bipush 0
      // 61: swap
      // 62: aastore
      // 63: ldc2_w -3478583033069828634
      // 66: lload 1
      // 67: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: aload 0
      // 6d: getfield a/R5.F La/Uj;
      // 70: ldc2_w -3477530766624971604
      // 73: lload 1
      // 74: invokedynamic Ð (Ljava/lang/Object;JJ)V bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
   }

   public boolean L() {
      return this.o;
   }

   public int q() {
      long var1 = a ^ 105322206385910L;
      long var3 = var1 ^ 119987054198653L;
      int var6 = this.r;
      String[] var10000 = a<"â">(623165173104968146L, var1);
      int var7 = 0;
      String[] var5 = var10000;

      label34:
      while (true) {
         int var10 = var7;

         label31:
         while (var10 < this.V.size()) {
            List var8 = a<"F">(this.V.get(var7), 622248897907075475L, var1);
            if (var5 != null) {
               return 0;
            }

            int var9 = 0;

            while (var9 < var8.size()) {
               var10 = var6 + a<"Ð">(a<"F">((l0)var8.get(var9), 623621689086751770L, var1), new Object[]{var3}, 630312419731683175L, var1);
               if (var5 != null) {
                  continue label31;
               }

               var6 = var10;
               var9++;
               if (var5 != null) {
                  break;
               }
            }

            var7++;
            if (var5 == null) {
               continue label34;
            }
            break;
         }

         return var6;
      }
   }

   CFF N(Object[] var1) {
      return this.j;
   }

   int G(Object[] var1) {
      return this.V.size();
   }

   private void L(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (this.o) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var4) {
         throw a<"â">(var4, 6012425396000882872L, var2);
      }
   }

   private void o(Object[] param1) {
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
      // 04: checkcast a/OB
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/R5.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -6886099547425298152
      // 1c: lload 3
      // 1d: invokedynamic â (JJ)[Ljava/lang/String; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: bipush 0
      // 23: istore 6
      // 25: astore 5
      // 27: iload 6
      // 29: aload 0
      // 2a: getfield a/R5.h La/II;
      // 2d: ldc2_w -6888114196845871745
      // 30: lload 3
      // 31: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: if_icmpge 8a
      // 39: aload 0
      // 3a: getfield a/R5.h La/II;
      // 3d: lload 3
      // 3e: lconst_1
      // 3f: lcmp
      // 40: ifle 53
      // 43: aload 5
      // 45: ifnonnull 80
      // 48: iload 6
      // 4a: ldc2_w -6887950340583021314
      // 4d: lload 3
      // 4e: invokedynamic Ð (Ljava/lang/Object;IJJ)La/OB; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 2
      // 54: if_acmpne 82
      // 57: goto 64
      // 5a: ldc2_w -6887057084260846684
      // 5d: lload 3
      // 5e: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/R5.h La/II;
      // 68: iload 6
      // 6a: ldc2_w -6887655060718133398
      // 6d: lload 3
      // 6e: invokedynamic Ð (Ljava/lang/Object;IJJ)La/OB; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: goto 80
      // 76: ldc2_w -6887057084260846684
      // 79: lload 3
      // 7a: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/R5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: pop
      // 81: return
      // 82: iinc 6 1
      // 85: aload 5
      // 87: ifnull 27
      // 8a: lconst_1
      // 8b: lload 3
      // 8c: lcmp
      // 8d: ifgt 39
      // 90: return
      // try (30 -> 44): 45 java/lang/IllegalArgumentException
      // try (38 -> 55): 56 java/lang/IllegalArgumentException
   }

   public static void l(String[] var0) {
      d = var0;
   }

   public static String[] J() {
      return d;
   }

   static {
      long var5 = a ^ 54614348805236L;
      b();
      if (a<"â">(-1574145450682883248L, var5) != null) {
         a<"â">(new String[2], -1574889278224810229L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 3255969920251095532L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 30;
         case 1 -> 40;
         case 2 -> 42;
         case 3 -> 48;
         case 4 -> 51;
         case 5 -> 25;
         case 6 -> 10;
         case 7 -> 59;
         case 8 -> 6;
         case 9 -> 16;
         case 10 -> 0;
         case 11 -> 37;
         case 12 -> 7;
         case 13 -> 47;
         case 14 -> 56;
         case 15 -> 39;
         case 16 -> 31;
         case 17 -> 57;
         case 18 -> 43;
         case 19 -> 17;
         case 20 -> 8;
         case 21 -> 33;
         case 22 -> 19;
         case 23 -> 32;
         case 24 -> 21;
         case 25 -> 24;
         case 26 -> 60;
         case 27 -> 41;
         case 28 -> 5;
         case 29 -> 55;
         case 30 -> 26;
         case 31 -> 34;
         case 32 -> 38;
         case 33 -> 61;
         case 34 -> 11;
         case 35 -> 45;
         case 36 -> 3;
         case 37 -> 52;
         case 38 -> 35;
         case 39 -> 29;
         case 40 -> 1;
         case 41 -> 53;
         case 42 -> 9;
         case 43 -> 15;
         case 44 -> 14;
         case 45 -> 2;
         case 46 -> 44;
         case 47 -> 27;
         case 48 -> 63;
         case 49 -> 23;
         case 50 -> 58;
         case 51 -> 36;
         case 52 -> 54;
         case 53 -> 12;
         case 54 -> 49;
         case 55 -> 20;
         case 56 -> 4;
         case 57 -> 18;
         case 58 -> 28;
         case 59 -> 62;
         case 60 -> 13;
         case 61 -> 46;
         case 62 -> 50;
         default -> 22;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "sQHq";
      c[1] = "\u00194\u001dQ(\u001d\u0012;\f\u001eO\u001d\u001f0\fQj0\u00012\u001e]c\u001f\u0007\u0010\u0013Sc\u0001\u0007<\u0004^";
      c[2] = "\r-E\n";
      c[3] = double.class;
      e[3] = "java/lang/Double";
      c[4] = "J}\u0007a";
      c[5] = "\\r\u000e*nlBz\u0014e\fpEg";
      c[6] = "z\u001c\u0000U";
      c[7] = "'x}H\u0005CRXvG\u0014\f/@e@\u001dEG";
      c[8] = "K\\\u0004\u0015\f\u000b>|\u000f\u001a\u001dD_r\u0004\u0011\u0019\u001e+";
      c[9] = boolean.class;
      e[9] = "java/lang/Boolean";
      c[10] = long.class;
      e[10] = "java/lang/Long";
      c[11] = float.class;
      e[11] = "java/lang/Float";
      c[12] = "u6";
      c[13] = "`{Ri";
      c[14] = "N\u0018r|";
      c[15] = void.class;
      e[15] = "java/lang/Void";
      c[16] = "Cg@\u0010";
      c[17] = "R'\u0016\u001f\u0019";
      c[18] = "\nB]\u0015k*\u007fbV\u001aze\u001el]\u0011~?j";
      c[19] = "Hx\u001d\u0015";
      c[20] = "\u0005#&v";
      c[21] = "Az\u0000\u00003&4Z\u000b\u000f\"iIB\u0018\b+ !";
      c[22] = "c\u00145\u0000";
      c[23] = "\u001eja\u0007";
      c[24] = "9wfO+02xw\u0000V(!\u007f~I";
      c[25] = "\u0000qmc\u000f0\u000b~|,b0\u000bch";
      c[26] = ",\"\u001df\u000e~Y\u0002\u0016i\u001f18\f\u001db\u001bkL";
      c[27] = "JK&\b\n|?k-\u0007\u001b3^e&\f\u001fi*";
      c[28] = int.class;
      e[28] = "java/lang/Integer";
      c[29] = "#w\u0001t";
      c[30] = "\u0017\u001b^pL\u0007b;U\u007f]H\u00035^tY\u0012w";
      c[31] = "qZ\u0006#";
      c[32] = "K}4\u0011!\u0005>]?\u001e0J_S4\u00154\u0010+";
      c[33] = "?\u0014kJX*4\u001bz\u00059$?\u0010~_";
      c[34] = "#zz\u0006c%ptsV\u00036Hv~\u0014n64-tR~F!cy\u0016b'-#\u007f\b\u0003";
      c[35] = "\u0018]wM\u001dM_\n)@eA\"\u0006pZZY\u001a^p^\u000e";
      c[36] = "av\rF\u000evog\u000f&\rFei^Z\u0005'i)XDd";
      c[37] = "QMaSe\u0019_\\c3f)CP!_rL\u0005F63p[FN&V6MQ\"";
      c[38] = "$C<JX,}\tm_\"#\u001fG?V\u001b!}\n!K\u001e";
      c[39] = "yiyml2wx{\rb\u0002y\u007f#56;kx}2\u0006kdo?lgg$i!\r";
      c[40] = "S\u0012\u0015S\u0012[\nXDFhKhO\u0016J\u0005E\u0014\u0014\u001c\f\u00155\u0001Z\u0011H\tT\r\u001a\u0017Vh";
      c[41] = "f\u0014#|BjkRa+xF\nS<\"\u001f)7\f7bB\u00170\tmtF*o\u0002-)x-jX;-Era\u0018f\u0013Bw;\u000eb.\u001d|{S\\)\u0018&mWav\u0013f0ifsIp4T9x\t-\nW1j\u001bjuT&\u007f\u001f\u0017";
      c[42] = "c!\u0014jrCm0\u0016\nZsc7N2(Jq0\u00105\u0018";
      c[43] = "&E2V\u001fUa\u0012l[g~\u001c\u0018dC\nI`Cn\u0005\u001a9\"\u0010s^\u001aF!\u0007fZg";
      c[44] = "\r\u0002QQ\u0006\t\u0004\u000f\bPx6<\u0003M\n\u0018\u001aLT]I\u0000f\u0002_HP\u0005\u0019\u0001H]Tx\u000fL[MR\u0019\u0003\f]S3";
      c[45] = "nZbn\u000bNp\ne4:D\u0000Tf0Q^b\t7:P5";
      c[46] = "7?-pD\u001d9*3u5\u0006X1,{R\u00058m-n\u0005|";
      c[47] = "\u0005F\u0001PsHB\u0011_]\u000bf?\u0014[\u0000{N\u000eBF^h";
      c[48] = "@\u0000\u000bP)\u0016I\rRQW:qSR\u000f<\u0017\u001fB\u0010J+y@LRR+\t\u0017\\\u0011JW";
      c[49] = "\n\u0007F;iV^\u0019J`\u0012\u0018f\u000bZ8n\b\u0007\u0007\u001a>pi";
      c[50] = "JgS\\|\u0011^y\bJC\u0003.o\u0007A)\u0015\u0011;\u0019Mrn";
      c[51] = "c\u0002kLqwm\u0013i,_Gk\u0003/Ak;0\tiQ\u001b.~\u0004-Mz\">\u00023,";
      c[52] = "Dokga|\u000385j\u0019h~m3=~.C28}#";
      c[53] = "^z^r'K\u00070\u000fg]\\e|^l>X\u001a\u007fIy:";
      c[54] = "\\a\u001bOk\u001aUlBN\u0015\u0005m2B\u0010~\u001b\u0003#\u0000Uiu";
      c[55] = "J=tyfh\u0013w%l\u001clq>}&ah\u0014x {g";
      c[56] = "6|T'ACq+\n*9f\f~\f}^\u00111!\u0007=\u0003";
      c[57] = "hGgB*\u0012%YzGI:T\u0016w\u0018%\u0019iW'\u0016wpd\u0016~Cs\u001d?Yw@I@0Ep\u0017/N>Kn{w\u001d-Ja\u0004t\n8N\u001c";
      c[58] = "wo\u00136+gi?\u0014l\u001a}\u0019nGctmx`R}q\u001c";
      c[59] = "?<-\u0003!Xxks\u000eYE\u0005>uY>\n8a~\u0019c";
      c[60] = "\u0010gW\u0006!\u000f\u0019j\u000e\u0007_>!4\u000eY4\u000eO%L\u001c#`\u0010+\u000e\u0004#\u0010G;M\u001c_";
      c[61] = "\u0019\u001dd\\\u0018]\u0010\u0010=]ft(\u001cx\u0007\u0006NXKhD\u001e2\u0012M5YX\u000fMFu\u0004f\bH\u001cc\u0000[WC\\>>\\R\u0019J:\u0003\u0003YY\u0017\u0004W\u0016[TLe[V]J-";
      c[62] = "\u000e41_p1\u0010d6\u0005A\u0001`?e\u0010,:\u001cdoV<J\t*b\u0012 +\u0005jd\fA";
      c[63] = "0TH2\u0012Vw\u0003\u0016?ju\nS\u001b:\u0006S7\u0012K4T";
      c[64] = "\u0019v0#%.Av4w]gz,\"b0f\u0006w($ \u0016\u0019pqw3x\b24`]";
      c[65] = "\nk.y\u0000%^u\"\"{_fb'\u007f\u0011aY69sJ\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, R5.class.getClassLoader());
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

      String var6 = e[var4];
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
            var12 = b(2387559282985056L, 0L);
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

      String var6 = e[var4];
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
            var23 = b(2387559282985056L, 0L);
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
            var23 = b(2387559282985056L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 204 && var8 != 'G' && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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
         throw new RuntimeException("a/R5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
