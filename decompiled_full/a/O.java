package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class O {
   private final Uj y;
   private final CFF l;
   private final LH H;
   private gM Y;
   private boolean t;
   private static final long a = odd.gT(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[54];
   private static final String[] d = new String[54];

   private O(long var1, gM var3, OB var4, @Nullable Uj var5, Object var6) {
      var1 = a ^ var1;
      long var10001 = var1 ^ 129700375992277L;
      int var7 = (int)((var1 ^ 129700375992277L) >>> 48);
      int var8 = (int)((var1 ^ 129700375992277L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var1 ^ 61842560344541L;
      long var12 = var1 ^ 6136114955027L;
      super();
      this.l = new CFF();
      this.Y = var3;
      this.y = var5;
      a<"C">(var3, new Object[]{var12}, 4799780517292082563L, var1);
      a<"C">(this.l, new Object[]{var4}, 4800799497280053358L, var1);
      this.H = new LH((short)var7, var3, var8, var4, var5, var9, a<"a">(new Object[]{var10, var4}, 4799161533412205488L, var1), this.l, var6);
   }

   public static O t(Pe var0, CE4 var1, gM var2, OB var3) {
      long var4 = a ^ 52724671676466L;
      long var6 = var4 ^ 22325826028547L;
      long var8 = var4 ^ 16138491782940L;
      long var10 = var4 ^ 30155633115813L;
      a<"a">(new Object[]{var1, var6, var2}, 7391627054967848160L, var4);
      a<"C">(var2, new Object[]{var8}, 7391310555562844556L, var4);
      Uj var12 = a<"C">(a<"C">(var0, 7391416389462585075L, var4), 7391682051609420584L, var4);

      try {
         PC var13 = a<"C">(var2, 7390906943399668387L, var4);

         Object var10000;
         label21: {
            try {
               if (var13 == null) {
                  var10000 = null;
                  break label21;
               }
            } catch (RuntimeException var15) {
               throw a<"a">(var15, 7390491814010734294L, var4);
            }

            var10000 = a<"C">(var1, var13, var12, 7391122771877115844L, var4);
         }

         Object var14 = var10000;
         return new O(var10, var2, var3, var12, var14);
      } catch (RuntimeException | Error var16) {
         a<"C">(var12, 7391469301319980806L, var4);
         throw var16;
      }
   }

   public static O K(Pe param0, CE4 param1, gM param2, OB param3, Object param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/O.a J
      // 003: ldc2_w 98354332302539
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 108637686364410
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 132136905186277
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 120865405976156
      // 01d: lxor
      // 01e: lstore 11
      // 020: pop2
      // 021: aload 1
      // 022: lload 7
      // 024: aload 2
      // 025: bipush 3
      // 026: anewarray 4
      // 029: dup_x1
      // 02a: swap
      // 02b: bipush 2
      // 02c: swap
      // 02d: aastore
      // 02e: dup_x2
      // 02f: dup_x2
      // 030: pop
      // 031: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 034: bipush 1
      // 035: swap
      // 036: aastore
      // 037: dup_x1
      // 038: swap
      // 039: bipush 0
      // 03a: swap
      // 03b: aastore
      // 03c: ldc2_w 1904216858594902041
      // 03f: lload 5
      // 041: invokedynamic a (Ljava/lang/Object;JJ)V bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w 1902805486301935776
      // 049: lload 5
      // 04b: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 2
      // 051: lload 9
      // 053: bipush 1
      // 054: anewarray 4
      // 057: dup_x2
      // 058: dup_x2
      // 059: pop
      // 05a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05d: bipush 0
      // 05e: swap
      // 05f: aastore
      // 060: ldc2_w 1903407777971264885
      // 063: lload 5
      // 065: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: aload 2
      // 06b: ldc2_w 1902964583657920090
      // 06e: lload 5
      // 070: invokedynamic C (Ljava/lang/Object;JJ)La/PC; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: astore 14
      // 077: astore 13
      // 079: aload 14
      // 07b: aload 13
      // 07d: ifnonnull 0b3
      // 080: ifnonnull 0b1
      // 083: goto 091
      // 086: ldc2_w 1903117901520484911
      // 089: lload 5
      // 08b: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: new java/lang/IllegalArgumentException
      // 094: dup
      // 095: aload 2
      // 096: ldc2_w 1903746518332692779
      // 099: lload 5
      // 09b: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: pop
      // 0a1: aconst_null
      // 0a2: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0a5: athrow
      // 0a6: ldc2_w 1903117901520484911
      // 0a9: lload 5
      // 0ab: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 14
      // 0b3: ldc2_w 1903619464329745653
      // 0b6: lload 5
      // 0b8: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: aload 4
      // 0bf: aconst_null
      // 0c0: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0c3: invokevirtual java/lang/Class.isInstance (Ljava/lang/Object;)Z
      // 0c6: ifne 102
      // 0c9: new java/lang/IllegalArgumentException
      // 0cc: dup
      // 0cd: aload 2
      // 0ce: ldc2_w 1903746518332692779
      // 0d1: lload 5
      // 0d3: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 14
      // 0da: ldc2_w 1903619464329745653
      // 0dd: lload 5
      // 0df: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 0e7: aload 4
      // 0e9: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0ec: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 0ef: pop
      // 0f0: pop
      // 0f1: pop
      // 0f2: aconst_null
      // 0f3: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0f6: athrow
      // 0f7: ldc2_w 1903117901520484911
      // 0fa: lload 5
      // 0fc: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: ldc2_w 1903580682080260618
      // 106: lload 5
      // 108: invokedynamic C (Ljava/lang/Object;JJ)La/Uj; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w 1904443379309420497
      // 110: lload 5
      // 112: invokedynamic C (Ljava/lang/Object;JJ)La/Uj; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: astore 15
      // 119: new a/O
      // 11c: dup
      // 11d: lload 11
      // 11f: aload 2
      // 120: aload 3
      // 121: aload 15
      // 123: aload 4
      // 125: invokespecial a/O.<init> (JLa/gM;La/OB;La/Uj;Ljava/lang/Object;)V
      // 128: areturn
      // 129: astore 16
      // 12b: aload 15
      // 12d: ldc2_w 1903528040822713343
      // 130: lload 5
      // 132: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 16
      // 139: athrow
      // try (90 -> 118): 118 java/lang/RuntimeException
      // try (69 -> 85): 85 java/lang/RuntimeException
      // try (66 -> 70): 71 java/lang/RuntimeException
      // try (130 -> 138): 139 java/lang/RuntimeException
      // try (130 -> 138): 139 java/lang/Error
   }

   public void Y(gM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O.a J
      // 03: ldc2_w 53241069050600
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 130684442556284
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 18907607891398
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -266989332462887293
      // 1b: lload 2
      // 1c: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 0
      // 24: aload 8
      // 26: ifnonnull 5a
      // 29: ldc2_w -265920912266388394
      // 2c: lload 2
      // 2d: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifeq 55
      // 35: goto 42
      // 38: ldc2_w -267310268154160116
      // 3b: lload 2
      // 3c: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: new java/lang/IllegalStateException
      // 45: dup
      // 46: aconst_null
      // 47: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 4a: athrow
      // 4b: ldc2_w -267310268154160116
      // 4e: lload 2
      // 4f: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 1
      // 56: aconst_null
      // 57: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 5a: checkcast a/gM
      // 5d: lload 6
      // 5f: bipush 1
      // 60: anewarray 4
      // 63: dup_x2
      // 64: dup_x2
      // 65: pop
      // 66: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69: bipush 0
      // 6a: swap
      // 6b: aastore
      // 6c: ldc2_w -267636154722239658
      // 6f: lload 2
      // 70: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: aload 8
      // 77: ifnonnull e6
      // 7a: aload 1
      // 7b: ldc2_w -266880973702975367
      // 7e: lload 2
      // 7f: invokedynamic C (Ljava/lang/Object;JJ)La/PC; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 0
      // 85: getfield a/O.Y La/gM;
      // 88: ldc2_w -266880973702975367
      // 8b: lload 2
      // 8c: invokedynamic C (Ljava/lang/Object;JJ)La/PC; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: if_acmpeq bf
      // 94: goto a1
      // 97: ldc2_w -267310268154160116
      // 9a: lload 2
      // 9b: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: new java/lang/IllegalArgumentException
      // a4: dup
      // a5: aload 1
      // a6: ldc2_w -267930913448345848
      // a9: lload 2
      // aa: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: pop
      // b0: aconst_null
      // b1: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // b4: athrow
      // b5: ldc2_w -267310268154160116
      // b8: lload 2
      // b9: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: aload 0
      // c0: getfield a/O.H La/LH;
      // c3: aload 1
      // c4: lload 4
      // c6: bipush 2
      // c7: anewarray 4
      // ca: dup_x2
      // cb: dup_x2
      // cc: pop
      // cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d0: bipush 1
      // d1: swap
      // d2: aastore
      // d3: dup_x1
      // d4: swap
      // d5: bipush 0
      // d6: swap
      // d7: aastore
      // d8: ldc2_w -267730850061180982
      // db: lload 2
      // dc: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: aload 0
      // e2: aload 1
      // e3: putfield a/O.Y La/gM;
      // e6: return
      // try (18 -> 25): 26 java/lang/RuntimeException
      // try (21 -> 35): 35 java/lang/RuntimeException
      // try (42 -> 68): 69 java/lang/RuntimeException
      // try (58 -> 83): 83 java/lang/RuntimeException
   }

   public void J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O.a J
      // 03: ldc2_w 104168542556944
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3869463221018613627
      // 0b: lload 1
      // 0c: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3e
      // 17: getfield a/O.t Z
      // 1a: ifeq 35
      // 1d: goto 2a
      // 20: ldc2_w 3869221463112324596
      // 23: lload 1
      // 24: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: return
      // 2b: ldc2_w 3869221463112324596
      // 2e: lload 1
      // 2f: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: getstatic a/O.b J
      // 39: l2i
      // 3a: putfield a/O.t Z
      // 3d: aload 0
      // 3e: getfield a/O.y La/Uj;
      // 41: ldc2_w 3869075198012261412
      // 44: lload 1
      // 45: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: return
      // try (8 -> 13): 14 java/lang/RuntimeException
      // try (11 -> 19): 19 java/lang/RuntimeException
   }

   public @Nullable Jl O(OB param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O.a J
      // 03: ldc2_w 50889294421349
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 56027143998064
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -304440779161986802
      // 14: lload 2
      // 15: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnonnull 4a
      // 22: ldc2_w -305580178278409253
      // 25: lload 2
      // 26: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifeq 49
      // 2e: goto 3b
      // 31: ldc2_w -304190206112146559
      // 34: lload 2
      // 35: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aconst_null
      // 3c: goto 6b
      // 3f: ldc2_w -304190206112146559
      // 42: lload 2
      // 43: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/O.H La/LH;
      // 4d: aload 1
      // 4e: lload 4
      // 50: bipush 2
      // 51: anewarray 4
      // 54: dup_x2
      // 55: dup_x2
      // 56: pop
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: bipush 1
      // 5b: swap
      // 5c: aastore
      // 5d: dup_x1
      // 5e: swap
      // 5f: bipush 0
      // 60: swap
      // 61: aastore
      // 62: ldc2_w -303745058881609853
      // 65: lload 2
      // 66: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Jl; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: areturn
      // try (14 -> 21): 22 java/lang/RuntimeException
      // try (17 -> 28): 28 java/lang/RuntimeException
   }

   public gM h() {
      return this.Y;
   }

   public boolean s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O.a J
      // 03: ldc2_w 125665779848562
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -877862474050563815
      // 0b: lload 1
      // 0c: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/O.t Z
      // 16: aload 3
      // 17: ifnonnull 59
      // 1a: ifne 58
      // 1d: goto 2a
      // 20: ldc2_w -878183661731425386
      // 23: lload 1
      // 24: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/O.y La/Uj;
      // 2e: ldc2_w -877672905611304628
      // 31: lload 1
      // 32: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 3
      // 38: ifnonnull 59
      // 3b: goto 48
      // 3e: ldc2_w -878183661731425386
      // 41: lload 1
      // 42: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ifeq 5c
      // 4b: goto 58
      // 4e: ldc2_w -878183661731425386
      // 51: lload 1
      // 52: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: bipush 1
      // 59: goto 5d
      // 5c: bipush 0
      // 5d: ireturn
      // try (8 -> 13): 14 java/lang/RuntimeException
      // try (12 -> 25): 26 java/lang/RuntimeException
      // try (18 -> 31): 32 java/lang/RuntimeException
   }

   public int i() {
      long var1 = a ^ 88922137571251L;
      long var3 = var1 ^ 128109104660171L;
      return a<"C">(this.H, new Object[]{var3}, -3957097527772404027L, var1);
   }

   long[] F(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 117138097361043L;
      return a<"C">(this.H, new Object[]{var4}, 6462690391158799257L, var2);
   }

   CFF i(Object[] var1) {
      return this.l;
   }

   public boolean L() {
      long var1 = a ^ 38284908429417L;
      String[] var3 = a<"a">(-1816529410570386430L, var1);

      try {
         int var10000 = a<"C">(this.l, new Object[0], -1816152406583414481L, var1);
         if (var3 != null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (RuntimeException var4) {
         throw a<"a">(var4, -1816287621802408307L, var1);
      }

      return false;
   }

   private static void j(Object[] var0) {
      CE4 var4 = (CE4)var0[0];
      long var2 = (Long)var0[1];
      gM var1 = (gM)var0[2];
      var2 = a ^ var2;

      try {
         if (a<"y">(a<"y">(a<"y">(var1, -8918678351429748942L, var2), -8919336938993288031L, var2), -8919080611614862752L, var2) != var4) {
            throw new IllegalArgumentException((String)null);
         }
      } catch (RuntimeException var5) {
         throw a<"a">(var5, -8919017048453274497L, var2);
      }
   }

   static {
      a();
      long var0 = a ^ 79544938533847L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 919853364149428571L;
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

   private static RuntimeException a(RuntimeException var0) {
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
         case 0 -> 6;
         case 1 -> 2;
         case 2 -> 63;
         case 3 -> 11;
         case 4 -> 19;
         case 5 -> 52;
         case 6 -> 48;
         case 7 -> 10;
         case 8 -> 53;
         case 9 -> 34;
         case 10 -> 24;
         case 11 -> 26;
         case 12 -> 35;
         case 13 -> 5;
         case 14 -> 32;
         case 15 -> 44;
         case 16 -> 40;
         case 17 -> 38;
         case 18 -> 39;
         case 19 -> 55;
         case 20 -> 41;
         case 21 -> 37;
         case 22 -> 50;
         case 23 -> 27;
         case 24 -> 62;
         case 25 -> 17;
         case 26 -> 31;
         case 27 -> 0;
         case 28 -> 9;
         case 29 -> 45;
         case 30 -> 61;
         case 31 -> 29;
         case 32 -> 25;
         case 33 -> 60;
         case 34 -> 57;
         case 35 -> 13;
         case 36 -> 7;
         case 37 -> 18;
         case 38 -> 16;
         case 39 -> 15;
         case 40 -> 49;
         case 41 -> 8;
         case 42 -> 14;
         case 43 -> 33;
         case 44 -> 28;
         case 45 -> 4;
         case 46 -> 56;
         case 47 -> 12;
         case 48 -> 22;
         case 49 -> 21;
         case 50 -> 51;
         case 51 -> 3;
         case 52 -> 23;
         case 53 -> 30;
         case 54 -> 42;
         case 55 -> 36;
         case 56 -> 47;
         case 57 -> 54;
         case 58 -> 1;
         case 59 -> 59;
         case 60 -> 20;
         case 61 -> 43;
         case 62 -> 58;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "ZU~";
      c[1] = "o\u0017I$zhd\u0018Xk\u0006qk\u0002V(1A}\u0015Z5 mj\u0018";
      c[2] = "\u000eJt!]";
      c[3] = "\riH$t?xIC+ep\u0019GH a*m";
      c[4] = int.class;
      d[4] = "java/lang/Integer";
      c[5] = "m~%x";
      c[6] = ";@uJF\u0004N`~EWK3xmB^\u0002[";
      c[7] = "\u00173P!";
      c[8] = "`Kq#";
      c[9] = "sQ=)fax^,f\u001bykY%/";
      c[10] = "S1w5gBX>fz\nBX#r";
      c[11] = "}\u001aV%]*\b:]*Lei4V!H?\u001d";
      c[12] = void.class;
      d[12] = "java/lang/Void";
      c[13] = "qA_/";
      c[14] = "\u001e#F'";
      c[15] = "c!JR\u0003i\u0016\u0001A]\u0012&w\u000fJV\u0016|\u0003";
      c[16] = "J\b\bql";
      c[17] = "v=\u0001Vor}2\u0010\u0019\u000e|v9\u0014C";
      c[18] = "P\u0017\u001e%";
      c[19] = "2h_J.SGHTE?\u001c&F_N;FR";
      c[20] = "F9Tqb;3\u0019_~stR\u0017Tuw.&";
      c[21] = "Dk";
      c[22] = "9g\u0003xm~LG\bw|1-I\u0003|xkY";
      c[23] = "\f,\u0000\u0016";
      c[24] = "_PxcN&*psl_iK~xg[3?";
      c[25] = "q\u00029l";
      c[26] = "\u001e]xB";
      c[27] = "'B#\n*jRb(\u0005;%3l#\u000e?\u007fG";
      c[28] = boolean.class;
      d[28] = "java/lang/Boolean";
      c[29] = "\u001aQ\u000ewa\noq\u0005xpE\u000e\u007f\u000est\u001fz";
      c[30] = "\u001f\"\u0010\u000e";
      c[31] = ",~\u0003j\u0012\u001c%3X0,\u007f@ \\<KZ!.SyM $s\u0006xTG0<[?,";
      c[32] = "|=i2\u0013>y2mr/\u001d\u001c705Czg#+g\u0014";
      c[33] = "!-\u0004?_r*-F]VMv/\u000beA=2y\u00111?tpmN#O0&w\u001a]";
      c[34] = "F26g\u0011]\u001c7lh~y\u007f/m7\u0019A\u001e!br\u001f;E6|vCD\u0005/j5~";
      c[35] = "\u0015M]\u001f#\u0016OH\u0007\u0010L\u001c,P\u0006O+\nM^\t\n-p\u001cC\u0017\u001f<AP\u0002\u0014\u000eL";
      c[36] = "]\"\u0007)\u001d6Wt\u0015\"oa<r\u0005~S2Fw\nz\u0013";
      c[37] = "\u001cMZXKv_T\u001d\f(V'\u000eMU\u0012sAJF\u000e\u0012\u0014";
      c[38] = "/!\u0016gz\n}i\u0011g\u0004\u0001F{\u001c1dC6f\u0001}~s";
      c[39] = "]\u00117egq\u0007I?'Vh`O5cl4\u0002\u001bs`,\t";
      c[40] = "\u0016\tY3cnLQQqRg+W\u0019<mdG\u000e\u0018$o\u0016";
      c[41] = "\u0001w\u0007ZC\u0007U1\u0004\u001a~\u001f?r\u001c\u0006F\u000e\u000f.\u0012\u0012\u0007e";
      c[42] = "r\u001a,)(+f\u0001~~\u0016\u000f\u0018@-=,mz\u0014k>lPqF~\"h)#\u000ey\"\u0016;u\u000f|,&3wOqE";
      c[43] = "2\u0001e$*i;L>~\u0014\u0016^_:rs/?Q57uUnL+\"dd\"\r(3\u0014";
      c[44] = ";H}lv%a\u0010u.G\u0016\u0006K&. 'gE)k&]6X7~7lz\u00194oG";
      c[45] = "\r$\u000ffy-W|\u0007$H\r0%\u0007z\"'\b/Qh)";
      c[46] = "\u001e\u000fLb5?\u0010P\u001a(\n8/ZN1m+V\b\u00066mU";
      c[47] = "\u0016''W_\u0015Do W!\u001d\u007f/>BM\u001cNc\u007fA\\l";
      c[48] = "\u001dZ\u0000\u000bt\u0017\u0014\u0017[QJFq\u0004_]-Q\u0010\nP\u0018++\u001fYF\u001arMM\u0015A\u0001J";
      c[49] = "G!\u0002'}nL!@E\u007fQJ\u007fL\"g0Dp\t$\u001daYn\u001c5,-\u0018m\rE";
      c[50] = "(\u001aD\u007f%\tzRC\u007f[5AK\u0015q<\u000e8\u0019]v<p";
      c[51] = "\u0016[#@~q\u001f\u0016x\u001a@<z\u0005|\u0016'7\u001b\u000bsS!M@\u001cmW}2\u0000\u0005{\u0014@";
      c[52] = "'\u0012 0eKw\u0002sc\u001e5H\u001e-fy\t)\u0010\"#\u007fs'\u0012 0eKw\u0002sc\u001e";
      c[53] = "i\u0004!\u0015jab\u0004cwq^eZb\u0017:.xG.\r\n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, O.class.getClassLoader());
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
            var12 = b(1260906140745563L, 0L);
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
            var23 = b(1260906140745563L, 0L);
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
            var23 = b(1260906140745563L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 'p' && var8 != 'P' && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("a/O" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
