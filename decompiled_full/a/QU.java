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
import lombok.Generated;

public class QU {
   private final ri a;
   private final ri p;
   private final ri b;
   private final ri M;
   private final ri Y;
   private final Az F;
   private final A_ g;
   private final Ax i;
   private final Ai Q;
   private final A6 D;
   private static int[] w;
   private static final long c = odd.gE(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] h = new Object[9];
   private static final String[] j = new String[9];

   public QU(xr var1, bZ var2) {
      long var3 = c ^ 59387136035390L;
      super();
      this.a = new ri(
         var2,
         N9.N(
            new int[]{
               a<"l">(28481, 880131786853487208L ^ var3),
               a<"l">(2969, 6575230498034710197L ^ var3),
               a<"l">(12629, 3762180753317383271L ^ var3),
               a<"l">(3147, 6927939949846622583L ^ var3),
               a<"l">(3147, 6927939949846622583L ^ var3)
            }
         )
      );
      this.p = new ri(
         var2,
         N9.N(
            new int[]{
               a<"l">(29528, 8682631676807679613L ^ var3),
               a<"l">(12629, 3762180753317383271L ^ var3),
               a<"l">(25349, 451467447273004590L ^ var3),
               a<"l">(326, 2315634175377079410L ^ var3),
               a<"l">(1054, 7564805452547717411L ^ var3)
            }
         )
      );
      int[] var10004 = new int[a<"l">(18832, 6421424131818403007L ^ var3)];
      var10004[0] = a<"l">(93, 4107372727066426731L ^ var3);
      var10004[1] = a<"l">(28868, 8095963327699324405L ^ var3);
      var10004[2] = a<"l">(1054, 7564805452547717411L ^ var3);
      var10004[3] = a<"l">(8530, 1267505462831668329L ^ var3);
      var10004[4] = a<"l">(23044, 8543330481281902387L ^ var3);
      var10004[5] = a<"l">(326, 2315634175377079410L ^ var3);
      this.b = new ri(var2, N9.N(var10004));
      var10004 = new int[a<"l">(18832, 6421424131818403007L ^ var3)];
      var10004[0] = a<"l">(23822, 2517817054571995184L ^ var3);
      var10004[1] = a<"l">(2482, 6838235291277096086L ^ var3);
      var10004[2] = a<"l">(1054, 7564805452547717411L ^ var3);
      var10004[3] = a<"l">(1054, 7564805452547717411L ^ var3);
      var10004[4] = a<"l">(8530, 1267505462831668329L ^ var3);
      var10004[5] = a<"l">(1054, 7564805452547717411L ^ var3);
      this.Y = new ri(var2, N9.N(var10004));
      var10004 = new int[a<"l">(26110, 5836090103898839238L ^ var3)];
      var10004[0] = a<"l">(19255, 4377837451222136334L ^ var3);
      var10004[1] = a<"l">(2482, 6838235291277096086L ^ var3);
      var10004[2] = a<"l">(9057, 5529256401548107339L ^ var3);
      var10004[3] = a<"l">(31974, 8937828524403524046L ^ var3);
      var10004[4] = a<"l">(2482, 6838235291277096086L ^ var3);
      var10004[5] = a<"l">(12274, 2547678512233697992L ^ var3);
      var10004[a<"l">(18832, 6421424131818403007L ^ var3)] = a<"l">(8414, 5839048387772800493L ^ var3);
      var10004[a<"l">(16765, 3863856247547870274L ^ var3)] = a<"l">(23822, 2517817054571995184L ^ var3);
      var10004[a<"l">(23366, 2781552927783429736L ^ var3)] = a<"l">(326, 2315634175377079410L ^ var3);
      var10004[a<"l">(30822, 381001401475532107L ^ var3)] = a<"l">(25349, 451467447273004590L ^ var3);
      var10004[a<"l">(2856, 5747232356342887960L ^ var3)] = a<"l">(12629, 3762180753317383271L ^ var3);
      var10004[a<"l">(11092, 6823882154528593505L ^ var3)] = a<"l">(2969, 6575230498034710197L ^ var3);
      this.M = new ri(var2, N9.N(var10004));
      this.F = new Az(var1);
      this.g = new A_(var1);
      this.i = new Ax(var1);
      this.Q = new Ai(var1);
      this.D = new A6(var1);
      this.F.P(this.a::P);
      this.g.P(this.p::P);
      this.i.P(this.b::P);
      this.Q.P(this.M::P);
      this.D.P(this.Y::P);
   }

   public QU O() {
      this.a.a();
      return this;
   }

   public boolean l() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/QU.c J
      // 03: ldc2_w 65393534316901
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6646128111811032477
      // 0b: lload 1
      // 0c: invokedynamic ÿ (JJ)[I bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/QU.a La/ri;
      // 16: invokevirtual a/ri.P ()Z
      // 19: aload 3
      // 1a: ifnull ce
      // 1d: ifne cd
      // 20: goto 2d
      // 23: ldc2_w -6645111747537318708
      // 26: lload 1
      // 27: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: getfield a/QU.p La/ri;
      // 31: invokevirtual a/ri.P ()Z
      // 34: aload 3
      // 35: ifnull ce
      // 38: goto 45
      // 3b: ldc2_w -6645111747537318708
      // 3e: lload 1
      // 3f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: ifne cd
      // 48: goto 55
      // 4b: ldc2_w -6645111747537318708
      // 4e: lload 1
      // 4f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: getfield a/QU.b La/ri;
      // 59: invokevirtual a/ri.P ()Z
      // 5c: aload 3
      // 5d: ifnull ce
      // 60: goto 6d
      // 63: ldc2_w -6645111747537318708
      // 66: lload 1
      // 67: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: ifne cd
      // 70: goto 7d
      // 73: ldc2_w -6645111747537318708
      // 76: lload 1
      // 77: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: getfield a/QU.M La/ri;
      // 81: invokevirtual a/ri.P ()Z
      // 84: aload 3
      // 85: ifnull ce
      // 88: goto 95
      // 8b: ldc2_w -6645111747537318708
      // 8e: lload 1
      // 8f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: ifne cd
      // 98: goto a5
      // 9b: ldc2_w -6645111747537318708
      // 9e: lload 1
      // 9f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/QU.Y La/ri;
      // a9: invokevirtual a/ri.P ()Z
      // ac: aload 3
      // ad: ifnull ce
      // b0: goto bd
      // b3: ldc2_w -6645111747537318708
      // b6: lload 1
      // b7: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: ifeq d1
      // c0: goto cd
      // c3: ldc2_w -6645111747537318708
      // c6: lload 1
      // c7: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: bipush 1
      // ce: goto d2
      // d1: bipush 0
      // d2: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (13 -> 24): 25 a/Pl
      // try (19 -> 30): 31 a/Pl
      // try (29 -> 40): 41 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (45 -> 56): 57 a/Pl
      // try (51 -> 62): 63 a/Pl
      // try (61 -> 72): 73 a/Pl
      // try (67 -> 78): 79 a/Pl
   }

   public void Z(a9 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/QU.c J
      // 003: ldc2_w 131056029959799
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 1501521638976044401
      // 00b: lload 3
      // 00c: invokedynamic ÿ (JJ)[I bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: getfield a/QU.a La/ri;
      // 017: aload 5
      // 019: ifnull 05a
      // 01c: invokevirtual a/ri.P ()Z
      // 01f: ifeq 049
      // 022: goto 02f
      // 025: ldc2_w 1501280164095327198
      // 028: lload 3
      // 029: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 0
      // 030: getfield a/QU.F La/Az;
      // 033: aload 1
      // 034: invokevirtual a/Az.Z (La/a9;)V
      // 037: aload 5
      // 039: ifnonnull 153
      // 03c: goto 049
      // 03f: ldc2_w 1501280164095327198
      // 042: lload 3
      // 043: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: aload 0
      // 04a: getfield a/QU.p La/ri;
      // 04d: goto 05a
      // 050: ldc2_w 1501280164095327198
      // 053: lload 3
      // 054: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 5
      // 05c: ifnull 09e
      // 05f: invokevirtual a/ri.P ()Z
      // 062: ifeq 08d
      // 065: goto 072
      // 068: ldc2_w 1501280164095327198
      // 06b: lload 3
      // 06c: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: getfield a/QU.g La/A_;
      // 076: aload 1
      // 077: iload 2
      // 078: invokevirtual a/A_.Y (La/a9;Z)V
      // 07b: aload 5
      // 07d: ifnonnull 153
      // 080: goto 08d
      // 083: ldc2_w 1501280164095327198
      // 086: lload 3
      // 087: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: getfield a/QU.b La/ri;
      // 091: goto 09e
      // 094: ldc2_w 1501280164095327198
      // 097: lload 3
      // 098: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 5
      // 0a0: ifnull 0e2
      // 0a3: invokevirtual a/ri.P ()Z
      // 0a6: ifeq 0d1
      // 0a9: goto 0b6
      // 0ac: ldc2_w 1501280164095327198
      // 0af: lload 3
      // 0b0: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: getfield a/QU.i La/Ax;
      // 0ba: aload 1
      // 0bb: iload 2
      // 0bc: invokevirtual a/Ax.l (La/a9;Z)V
      // 0bf: aload 5
      // 0c1: ifnonnull 153
      // 0c4: goto 0d1
      // 0c7: ldc2_w 1501280164095327198
      // 0ca: lload 3
      // 0cb: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: aload 0
      // 0d2: getfield a/QU.M La/ri;
      // 0d5: goto 0e2
      // 0d8: ldc2_w 1501280164095327198
      // 0db: lload 3
      // 0dc: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 5
      // 0e4: ifnull 138
      // 0e7: invokevirtual a/ri.P ()Z
      // 0ea: ifeq 115
      // 0ed: goto 0fa
      // 0f0: ldc2_w 1501280164095327198
      // 0f3: lload 3
      // 0f4: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: getfield a/QU.Q La/Ai;
      // 0fe: aload 1
      // 0ff: iload 2
      // 100: invokevirtual a/Ai.z (La/a9;Z)V
      // 103: aload 5
      // 105: ifnonnull 153
      // 108: goto 115
      // 10b: ldc2_w 1501280164095327198
      // 10e: lload 3
      // 10f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: aload 5
      // 118: ifnull 14c
      // 11b: goto 128
      // 11e: ldc2_w 1501280164095327198
      // 121: lload 3
      // 122: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: getfield a/QU.Y La/ri;
      // 12b: goto 138
      // 12e: ldc2_w 1501280164095327198
      // 131: lload 3
      // 132: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: invokevirtual a/ri.P ()Z
      // 13b: ifeq 153
      // 13e: aload 0
      // 13f: goto 14c
      // 142: ldc2_w 1501280164095327198
      // 145: lload 3
      // 146: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: getfield a/QU.D La/A6;
      // 14f: aload 1
      // 150: invokevirtual a/A6.C (La/a9;)V
      // 153: return
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 25): 26 a/Pl
      // try (19 -> 32): 33 a/Pl
      // try (37 -> 41): 42 a/Pl
      // try (39 -> 53): 54 a/Pl
      // try (46 -> 60): 61 a/Pl
      // try (65 -> 69): 70 a/Pl
      // try (67 -> 81): 82 a/Pl
      // try (74 -> 88): 89 a/Pl
      // try (93 -> 97): 98 a/Pl
      // try (95 -> 109): 110 a/Pl
      // try (102 -> 117): 118 a/Pl
      // try (114 -> 123): 124 a/Pl
      // try (128 -> 131): 132 a/Pl
   }

   @Generated
   public ri R() {
      return this.a;
   }

   @Generated
   public ri s() {
      return this.p;
   }

   @Generated
   public ri k() {
      return this.b;
   }

   @Generated
   public ri Q() {
      return this.M;
   }

   @Generated
   public ri L() {
      return this.Y;
   }

   @Generated
   public Az T() {
      return this.F;
   }

   @Generated
   public A_ s() {
      return this.g;
   }

   @Generated
   public Ax i() {
      return this.i;
   }

   @Generated
   public Ai q() {
      return this.Q;
   }

   @Generated
   public A6 T() {
      return this.D;
   }

   public static void W(int[] var0) {
      w = var0;
   }

   public static int[] X() {
      return w;
   }

   static {
      long var11 = c ^ 131526208293773L;
      a();
      int[] var10000 = new int[1];
      b<"ÿ">(var10000, 1814927136381506837L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[26];
      int var3 = 0;
      String var4 = "÷M\\sùà\u0016¸1,¦_Ð¿\u0006Ï|\u009dÄK\u009b/Þm\fB^Éw\u00182`\u0003¦\u0007`6sÌýlÄNüæ\u0015MçÕ\u0001î\u001aú\nÞ\u0095\u0011i\u0084d¦/l\u0011,\u0084òïÓ>ö\u0016á&KY\u0016yAå½Õ1-\rnï¨Îa4*z1ÉZ(\u001fJäv¬¤A\\EËæ\bZgëKvÞ80\u0000+ÞX\u008d\u000b\u0090ógsÀ\b\u0002ó\u008bô¸\\#D\u0098*\u001e>@à|0\u0083rÎ×D&éýÞ\u008eÌøE$é\u00821\u0014¹\u0096{ÍÛâ©39ùK\u0016ß§ç\u0091ÈShíáÂçº37\u0087\u0085õ";
      int var5 = "÷M\\sùà\u0016¸1,¦_Ð¿\u0006Ï|\u009dÄK\u009b/Þm\fB^Éw\u00182`\u0003¦\u0007`6sÌýlÄNüæ\u0015MçÕ\u0001î\u001aú\nÞ\u0095\u0011i\u0084d¦/l\u0011,\u0084òïÓ>ö\u0016á&KY\u0016yAå½Õ1-\rnï¨Îa4*z1ÉZ(\u001fJäv¬¤A\\EËæ\bZgëKvÞ80\u0000+ÞX\u008d\u000b\u0090ógsÀ\b\u0002ó\u008bô¸\\#D\u0098*\u001e>@à|0\u0083rÎ×D&éýÞ\u008eÌøE$é\u00821\u0014¹\u0096{ÍÛâ©39ùK\u0016ß§ç\u0091ÈShíáÂçº37\u0087\u0085õ"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     d = var6;
                     e = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "\u0003Äï.\u0002\u0018R~X\u008aL¶qC±\u008d";
                  var5 = "\u0003Äï.\u0002\u0018R~X\u008aL¶qC±\u008d".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9633;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/QU", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/QU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 9;
         case 2 -> 40;
         case 3 -> 59;
         case 4 -> 7;
         case 5 -> 6;
         case 6 -> 47;
         case 7 -> 11;
         case 8 -> 60;
         case 9 -> 55;
         case 10 -> 4;
         case 11 -> 0;
         case 12 -> 35;
         case 13 -> 5;
         case 14 -> 44;
         case 15 -> 41;
         case 16 -> 34;
         case 17 -> 58;
         case 18 -> 28;
         case 19 -> 27;
         case 20 -> 57;
         case 21 -> 51;
         case 22 -> 24;
         case 23 -> 15;
         case 24 -> 8;
         case 25 -> 10;
         case 26 -> 31;
         case 27 -> 61;
         case 28 -> 32;
         case 29 -> 22;
         case 30 -> 56;
         case 31 -> 43;
         case 32 -> 38;
         case 33 -> 48;
         case 34 -> 54;
         case 35 -> 39;
         case 36 -> 30;
         case 37 -> 3;
         case 38 -> 62;
         case 39 -> 63;
         case 40 -> 1;
         case 41 -> 14;
         case 42 -> 36;
         case 43 -> 21;
         case 44 -> 16;
         case 45 -> 13;
         case 46 -> 50;
         case 47 -> 53;
         case 48 -> 26;
         case 49 -> 33;
         case 50 -> 29;
         case 51 -> 17;
         case 52 -> 46;
         case 53 -> 45;
         case 54 -> 19;
         case 55 -> 49;
         case 56 -> 25;
         case 57 -> 52;
         case 58 -> 2;
         case 59 -> 37;
         case 60 -> 18;
         case 61 -> 20;
         case 62 -> 42;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "6bNe";
      h[1] = "1c%T";
      h[2] = "5x";
      h[3] = "ZX";
      h[4] = void.class;
      j[4] = "java/lang/Void";
      h[5] = "Q\u000bYB5cZ\u0004H\rTmQ\u000fLW";
      h[6] = "P3!0!T\nqb_B0\u000bj0\"y\r]i0'\u001d\nJg'oo]Pj=_";
      h[7] = "qL\naq\u001d+\u000eI\u000e$y)OJs&E*\tOdM@,I\reqCjL\u001a\u000e";
      h[8] = "U ~\u001e~p\u000fb=q\u0012\u0014\u000eyo\f&)Xzo\tB";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, QU.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(381084544981415L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(381084544981415L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(381084544981415L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 252 && var8 != 237 && var8 != 210 && var8 != '$') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/QU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
