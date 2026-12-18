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

public class x9 extends xn {
   static Map<UUID, Integer> k;
   private final AQ J;
   private static final long c = odd.ue(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap g;
   private static final Map h = new HashMap(13);
   private static final long[] q;
   private static final ConcurrentMap s;
   private static final Map t;
   private static final Object[] u = new Object[56];
   private static final String[] v = new String[56];

   public x9() {
      long var1 = c ^ 64505941969562L;
      super(a<"m">(8657, 4269894093219641968L ^ var1), a<"m">(5289, 8391493530758713097L ^ var1));
      int[] var10004 = new int[d<"g">(21969, 628148569735314590L ^ var1)];
      var10004[0] = d<"g">(7944, 4733601313235498569L ^ var1);
      var10004[1] = d<"g">(11630, 5659506324044399661L ^ var1);
      var10004[2] = d<"g">(30377, 413104933949906926L ^ var1);
      var10004[3] = d<"g">(31062, 709923331640528916L ^ var1);
      var10004[4] = d<"g">(25001, 8081332798638721252L ^ var1);
      var10004[5] = d<"g">(32560, 7124136357225535102L ^ var1);
      var10004[d<"g">(19721, 1009338755714982985L ^ var1)] = d<"g">(24728, 3261153682235066836L ^ var1);
      var10004[d<"g">(16750, 9063807764448127013L ^ var1)] = d<"g">(25001, 8081332798638721252L ^ var1);
      var10004[d<"g">(31219, 6717172173625331872L ^ var1)] = d<"g">(19735, 4133688371346613331L ^ var1);
      var10004[d<"g">(25816, 8541413816575135134L ^ var1)] = d<"g">(31062, 709923331640528916L ^ var1);
      var10004[d<"g">(27320, 3245445382346605553L ^ var1)] = d<"g">(28563, 4428864123178288854L ^ var1);
      var10004[d<"g">(9310, 1863234502543002900L ^ var1)] = d<"g">(10304, 49608726705946888L ^ var1);
      this.J = (AQ)e<"w">(new AQ(this, e<"P">(var10004, -841440102055975856L, var1)), true, -840505924111463869L, var1);
      e<"w">(this, mJ.S, -840912161112371400L, var1);
   }

   @Override
   protected List<mC> z(SI var1, boolean var2) {
      long var3 = c ^ 121020310012067L;
      long var5 = var3 ^ 66899448724005L;
      Object[] var10005 = new Object[]{null, null, var2};
      var10005[1] = var5;
      var10005[0] = var1;
      int var7 = e<"w">(this, var10005, -113842148622339469L, var3);

      try {
         if (var7 < 0) {
            return List.of();
         }
      } catch (Pl var8) {
         throw e<"P">(var8, -113913974093233858L, var3);
      }

      return List.of(
         new mC(
            e<"w">(e<"w">(e<"P">(-112670873492156407L, var3), -114123329762375719L, var3), e<"M">(-113460680496223087L, var3), -113587868933549194L, var3),
            e<"w">(this, new Object[]{var7}, -113955666284700901L, var3)
         )
      );
   }

   public static void j(vx param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/x9.c J
      // 003: ldc2_w 52590748482445
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -8845008461494544513
      // 00b: lload 1
      // 00c: invokedynamic P (JJ)Ljava/lang/String; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: ldc2_w -8844782150822385339
      // 015: lload 1
      // 016: invokedynamic M (JJ)La/mx; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: ldc2_w -8844170717626744825
      // 01e: lload 1
      // 01f: invokedynamic w (Ljava/lang/Object;JJ)La/CE2; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ifnonnull 032
      // 027: return
      // 028: ldc2_w -8843651171063219696
      // 02b: lload 1
      // 02c: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: aload 0
      // 033: ldc2_w -8844782150822385339
      // 036: lload 1
      // 037: invokedynamic M (JJ)La/mx; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w -8844170717626744825
      // 03f: lload 1
      // 040: invokedynamic w (Ljava/lang/Object;JJ)La/CE2; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w -8844829803267619464
      // 048: lload 1
      // 049: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)La/SI; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: astore 4
      // 050: aload 4
      // 052: aload 3
      // 053: ifnonnull 078
      // 056: instanceof a/CEs
      // 059: ifeq 081
      // 05c: goto 069
      // 05f: ldc2_w -8843651171063219696
      // 062: lload 1
      // 063: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 4
      // 06b: goto 078
      // 06e: ldc2_w -8843651171063219696
      // 071: lload 1
      // 072: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: checkcast a/CEs
      // 07b: astore 5
      // 07d: aload 3
      // 07e: ifnull 08c
      // 081: return
      // 082: ldc2_w -8843651171063219696
      // 085: lload 1
      // 086: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 0
      // 08d: ldc2_w -8844390511146560385
      // 090: lload 1
      // 091: invokedynamic w (Ljava/lang/Object;JJ)La/Do; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: astore 6
      // 098: aload 6
      // 09a: aload 3
      // 09b: ifnonnull 0f4
      // 09e: ldc2_w -8844010241762374230
      // 0a1: lload 1
      // 0a2: invokedynamic M (JJ)La/Do; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: if_acmpne 0e5
      // 0aa: goto 0b7
      // 0ad: ldc2_w -8843651171063219696
      // 0b0: lload 1
      // 0b1: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: getstatic a/x9.k Ljava/util/Map;
      // 0ba: aload 5
      // 0bc: ldc2_w -8844881461971196097
      // 0bf: lload 1
      // 0c0: invokedynamic w (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: bipush 1
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 0ce: invokeinterface java/util/Map.merge (Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object; 4
      // 0d3: pop
      // 0d4: aload 3
      // 0d5: ifnull 118
      // 0d8: goto 0e5
      // 0db: ldc2_w -8843651171063219696
      // 0de: lload 1
      // 0df: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 6
      // 0e7: goto 0f4
      // 0ea: ldc2_w -8843651171063219696
      // 0ed: lload 1
      // 0ee: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: ldc2_w -8844984618003206391
      // 0f7: lload 1
      // 0f8: invokedynamic M (JJ)La/Do; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: if_acmpne 118
      // 100: aload 5
      // 102: ldc2_w -8843852364273889004
      // 105: lload 1
      // 106: invokedynamic P (Ljava/lang/Object;JJ)V bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: goto 118
      // 10e: ldc2_w -8843651171063219696
      // 111: lload 1
      // 112: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: return
      // try (8 -> 16): 16 a/Pl
      // try (31 -> 36): 37 a/Pl
      // try (34 -> 42): 43 a/Pl
      // try (49 -> 52): 52 a/Pl
      // try (61 -> 68): 69 a/Pl
      // try (64 -> 85): 86 a/Pl
      // try (73 -> 91): 92 a/Pl
      // try (96 -> 104): 105 a/Pl
   }

   public static boolean K(CEs param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/x9.c J
      // 03: ldc2_w 68331003507875
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3860105654155192239
      // 0b: lload 1
      // 0c: invokedynamic P (JJ)Ljava/lang/String; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 28
      // 17: ifnull 9d
      // 1a: goto 27
      // 1d: ldc2_w -3860961552318433986
      // 20: lload 1
      // 21: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aload 0
      // 28: aload 3
      // 29: ifnonnull aa
      // 2c: ldc2_w -3861093414906390302
      // 2f: lload 1
      // 30: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ifeq a9
      // 38: goto 45
      // 3b: ldc2_w -3860961552318433986
      // 3e: lload 1
      // 3f: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: aload 3
      // 47: ifnonnull aa
      // 4a: goto 57
      // 4d: ldc2_w -3860961552318433986
      // 50: lload 1
      // 51: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: ldc2_w -3859740560536140317
      // 5a: lload 1
      // 5b: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: fconst_0
      // 61: fcmpl
      // 62: ifle a9
      // 65: goto 72
      // 68: ldc2_w -3860961552318433986
      // 6b: lload 1
      // 6c: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 0
      // 73: aload 3
      // 74: ifnonnull aa
      // 77: goto 84
      // 7a: ldc2_w -3860961552318433986
      // 7d: lload 1
      // 7e: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: ldc2_w -3861230081733734822
      // 87: lload 1
      // 88: invokedynamic w (Ljava/lang/Object;JJ)I bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ifgt a9
      // 90: goto 9d
      // 93: ldc2_w -3860961552318433986
      // 96: lload 1
      // 97: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: bipush 0
      // 9e: ireturn
      // 9f: ldc2_w -3860961552318433986
      // a2: lload 1
      // a3: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 0
      // aa: ldc2_w -3861200266902266310
      // ad: lload 1
      // ae: invokedynamic P (Ljava/lang/Object;JJ)V bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: bipush 1
      // b4: ireturn
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 24): 25 a/Pl
      // try (20 -> 32): 33 a/Pl
      // try (29 -> 43): 44 a/Pl
      // try (37 -> 51): 52 a/Pl
      // try (48 -> 60): 61 a/Pl
      // try (56 -> 67): 67 a/Pl
   }

   public static void M(SI param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/x9.c J
      // 03: ldc2_w 42676596771166
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4004613411224593836
      // 0b: lload 1
      // 0c: invokedynamic P (JJ)Ljava/lang/String; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: instanceof a/CEs
      // 1a: ifeq 48
      // 1d: goto 2a
      // 20: ldc2_w 4005392325588715715
      // 23: lload 1
      // 24: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 4005392325588715715
      // 31: lload 1
      // 32: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: checkcast a/CEs
      // 3b: astore 4
      // 3d: aload 4
      // 3f: ldc2_w 4005769510458057671
      // 42: lload 1
      // 43: invokedynamic P (Ljava/lang/Object;JJ)V bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   public static void q(CEs param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/x9.c J
      // 03: ldc2_w 23107578222201
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1678701942066939253
      // 0b: lload 1
      // 0c: invokedynamic P (JJ)Ljava/lang/String; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 46
      // 17: ifnull 47
      // 1a: goto 27
      // 1d: ldc2_w -1679507528782489628
      // 20: lload 1
      // 21: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: getstatic a/x9.k Ljava/util/Map;
      // 2a: aload 0
      // 2b: ldc2_w -1678556246617584949
      // 2e: lload 1
      // 2f: invokedynamic w (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 39: goto 46
      // 3c: ldc2_w -1679507528782489628
      // 3f: lload 1
      // 40: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: pop
      // 47: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 23): 24 a/Pl
   }

   public static void Q() {
      k.clear();
   }

   private static int d(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = c ^ var2;
      return k.getOrDefault(e<"w">((CEs)var0[1], 8267632455553585347L, var2), 0);
   }

   private int L(Object[] param1) {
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
      // 004: checkcast a/SI
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Boolean
      // 018: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01b: istore 5
      // 01d: pop
      // 01e: getstatic a/x9.c J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 90003347666679
      // 029: lxor
      // 02a: lstore 6
      // 02c: pop2
      // 02d: ldc2_w -5003672688586118992
      // 030: lload 3
      // 031: invokedynamic P (JJ)Ljava/lang/String; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 8
      // 038: iload 5
      // 03a: aload 8
      // 03c: ifnonnull 05f
      // 03f: ifeq 05b
      // 042: goto 04f
      // 045: ldc2_w -5005083014950812193
      // 048: lload 3
      // 049: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 2
      // 050: ireturn
      // 051: ldc2_w -5005083014950812193
      // 054: lload 3
      // 055: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 2
      // 05c: instanceof a/CEs
      // 05f: aload 8
      // 061: ifnonnull 08d
      // 064: ifeq 07f
      // 067: goto 074
      // 06a: ldc2_w -5005083014950812193
      // 06d: lload 3
      // 06e: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 2
      // 075: checkcast a/CEs
      // 078: astore 9
      // 07a: aload 8
      // 07c: ifnull 08e
      // 07f: bipush -1
      // 080: goto 08d
      // 083: ldc2_w -5005083014950812193
      // 086: lload 3
      // 087: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ireturn
      // 08e: lload 6
      // 090: aload 9
      // 092: bipush 2
      // 093: anewarray 140
      // 096: dup_x1
      // 097: swap
      // 098: bipush 1
      // 099: swap
      // 09a: aastore
      // 09b: dup_x2
      // 09c: dup_x2
      // 09d: pop
      // 09e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a1: bipush 0
      // 0a2: swap
      // 0a3: aastore
      // 0a4: ldc2_w -5003800108246822302
      // 0a7: lload 3
      // 0a8: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: istore 10
      // 0af: iload 10
      // 0b1: lconst_0
      // 0b2: lload 3
      // 0b3: lcmp
      // 0b4: ifgt 0ec
      // 0b7: aload 8
      // 0b9: ifnonnull 0ec
      // 0bc: ifgt 105
      // 0bf: goto 0cc
      // 0c2: ldc2_w -5005083014950812193
      // 0c5: lload 3
      // 0c6: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: getfield a/x9.J La/AQ;
      // 0d0: ldc2_w -5004411646577428013
      // 0d3: lload 3
      // 0d4: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: checkcast java/lang/Boolean
      // 0dc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0df: goto 0ec
      // 0e2: ldc2_w -5005083014950812193
      // 0e5: lload 3
      // 0e6: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 8
      // 0ee: ifnonnull 102
      // 0f1: ifeq 105
      // 0f4: goto 101
      // 0f7: ldc2_w -5005083014950812193
      // 0fa: lload 3
      // 0fb: invokedynamic P (Ljava/lang/Object;JJ)La/Pl; bsm=a/x9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: bipush -1
      // 102: goto 107
      // 105: iload 10
      // 107: ireturn
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
      // try (50 -> 53): 54 a/Pl
      // try (61 -> 64): 65 a/Pl
      // try (90 -> 98): 99 a/Pl
      // try (97 -> 110): 111 a/Pl
      // try (115 -> 118): 119 a/Pl
   }

   private String F(Object[] var1) {
      return Integer.toString(Math.max(0, (Integer)var1[0]));
   }

   static {
      a();
      long var11 = c ^ 120863012093984L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "Ý¸ZÝ\u0010èåÛ\u0089\u000eO\u009bøÐÔW\\\u009bÖ=3h\u0085q Á\\$©}\u0007J\u009f\r6\u0010¸\u0011tLX§\u0014H?çN\u0089îå\u0095\u0094C®\u0089!@";
      int var19 = "Ý¸ZÝ\u0010èåÛ\u0089\u000eO\u009bøÐÔW\\\u009bÖ=3h\u0085q Á\\$©}\u0007J\u009f\r6\u0010¸\u0011tLX§\u0014H?çN\u0089îå\u0095\u0094C®\u0089!@"
         .length();
      char var16 = 24;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            d = var20;
            g = new ConcurrentHashMap();
            t = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[17];
            int var3 = 0;
            String var4 = ",OÄ|t`Øn\u0004çº<×üÕ)\u009cµtB§\u0012P°sD\b¯u\u0010mÝÝjH\nÁq½\nE<éç½w\u0094ùâ]\u0095ÃÆ¯'pãep¨\u00181ýR\u009dpË4ØB\u0096¦÷v_E{pÌ\u009f-õ©\u0007\u009a'\u000f\u0092AºNcfÚtÅãh+Ên\u0093\u00ad½õ;úÈ:\u0098s\u0090lbL´^z#\u0080";
            int var5 = ",OÄ|t`Øn\u0004çº<×üÕ)\u009cµtB§\u0012P°sD\b¯u\u0010mÝÝjH\nÁq½\nE<éç½w\u0094ùâ]\u0095ÃÆ¯'pãep¨\u00181ýR\u009dpË4ØB\u0096¦÷v_E{pÌ\u009f-õ©\u0007\u009a'\u000f\u0092AºNcfÚtÅãh+Ên\u0093\u00ad½õ;úÈ:\u0098s\u0090lbL´^z#\u0080"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           q = var6;
                           s = new ConcurrentHashMap();
                           k = new HashMap<>();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "ý(\u0085rw\u0081\nº¸ä »8ÇO1";
                        var5 = "ý(\u0085rw\u0081\nº¸ä »8ÇO1".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28670;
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
         throw new RuntimeException("a/x9", var11);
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
         throw new RuntimeException("a/x9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7453;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = s.get(var14);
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
      long var5 = q[var3];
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
         throw new RuntimeException("a/x9", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = s.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/x9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      }

      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 35;
         case 2 -> 63;
         case 3 -> 1;
         case 4 -> 29;
         case 5 -> 9;
         case 6 -> 34;
         case 7 -> 37;
         case 8 -> 8;
         case 9 -> 20;
         case 10 -> 54;
         case 11 -> 11;
         case 12 -> 18;
         case 13 -> 16;
         case 14 -> 40;
         case 15 -> 59;
         case 16 -> 49;
         case 17 -> 4;
         case 18 -> 53;
         case 19 -> 46;
         case 20 -> 41;
         case 21 -> 58;
         case 22 -> 38;
         case 23 -> 13;
         case 24 -> 44;
         case 25 -> 47;
         case 26 -> 60;
         case 27 -> 14;
         case 28 -> 48;
         case 29 -> 33;
         case 30 -> 31;
         case 31 -> 3;
         case 32 -> 57;
         case 33 -> 30;
         case 34 -> 28;
         case 35 -> 39;
         case 36 -> 15;
         case 37 -> 62;
         case 38 -> 51;
         case 39 -> 56;
         case 40 -> 45;
         case 41 -> 19;
         case 42 -> 43;
         case 43 -> 23;
         case 44 -> 32;
         case 45 -> 52;
         case 46 -> 61;
         case 47 -> 50;
         case 48 -> 36;
         case 49 -> 10;
         case 50 -> 22;
         case 51 -> 12;
         case 52 -> 21;
         case 53 -> 0;
         case 54 -> 6;
         case 55 -> 55;
         case 56 -> 7;
         case 57 -> 17;
         case 58 -> 5;
         case 59 -> 25;
         case 60 -> 27;
         case 61 -> 42;
         case 62 -> 26;
         default -> 24;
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

      v[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      u[0] = "6\u0010)\u0005";
      u[1] = "\u0002SbO";
      u[2] = "\u0001;_\u0014&";
      u[3] = "g7{N";
      u[4] = "\u0010f\u0006\u0018";
      u[5] = "'jI<";
      u[6] = "n`\u000bi";
      u[7] = "Q@a\u0003\u001ay$`j\f\u000b6Ena\u0007\u000fl1";
      u[8] = "~dS]>2ukB\u0012C*flK[";
      u[9] = "/`S)XBZ@X&I\r;NS-MWO";
      u[10] = int.class;
      v[10] = "java/lang/Integer";
      u[11] = " :@\u001b";
      u[12] = "9m[\u0006x";
      u[13] = void.class;
      v[13] = "java/lang/Void";
      u[14] = "t\u001br\u0014";
      u[15] = "\u001eVl\u0005";
      u[16] = "C7r\u0004";
      u[17] = "\u001aY<[-'\u0004Q&\u0014V\u00079|";
      u[18] = "\u007f_k6";
      u[19] = "\u0016/9\u0007";
      u[20] = "/\u0016+h";
      u[21] = "M\n\u0007y\\";
      u[22] = "n[xj>?\u001b{se/pzuxn+*\u000e";
      u[23] = "$lct";
      u[24] = "n\u001dA{\b\"e\u0012P4i,n\u0019Tn";
      u[25] = float.class;
      v[25] = "java/lang/Float";
      u[26] = boolean.class;
      v[26] = "java/lang/Boolean";
      u[27] = "cy\\\u0007";
      u[28] = "os)0";
      u[29] = "0GQ\u0014";
      u[30] = "L9`g";
      u[31] = "M\t";
      u[32] = "\"VSS\"| SN\u0013^FK\u0002Z\bf36[FV>";
      u[33] = "R\u0013\u001e9\u00144\u0003S\u0018?x\u001bb\r\t(@e\u0002UH7B]";
      u[34] = "R3\u0019C)S\u000e1BV\u0017Vi9\u0017BuF\u0011kM\u0013i:Vh\u0010UvG\fh\u0016\u0012\u0017";
      u[35] = "2\u0004\u001fm741L\u0002R\u000f[2\u0004\u001fm741L\u0002R";
      u[36] = "5 I'eH}z\r:\u001ac\u0005'J, Ui`K+$,";
      u[37] = "n\u001cc%ii~G&:\u0017z\u0004\u0015{'n}n\u0005 bq";
      u[38] = "@E^9I>\u0011\u0005X?%6pQE\"L1\n\u0003_$KW";
      u[39] = "\u0013\f\u000f>/\u0017\u0012G\u0010wA\u001b\u007f[\u0005~9\u0000\u0000VGl*r\u0013FBu>L\u0002R\u0012\u007fA";
      u[40] = ")\u000e.\u001fCKp\u0012pGrT@\u000e-\u001b\u0012\n.\u0012p\\\u001b6";
      u[41] = "Q@G\t\fK\rB\u001c\u001c2njF\u0011[O\u001a\u000eFS\u0006C\"\bFE\tR\u0012\r\u001dO\u001c2";
      u[42] = "lc_n\u0014w`aQ4\u007f \u00033H(\u0013qxgWoON";
      u[43] = "sw\u0012Tq;c,WK\u000f\f\u0019~\nVv/snQ\u0013i";
      u[44] = ";q.|:\u0015y b\u0001\u000ew|d3d\"\u0019 z5z@M+t+c*\f:\"?\u0001";
      u[45] = "*@\u0001YrE+\u000b\u001e\u0010\u001c]F\u0011\u0012\u0013e^,\u0001IVz ";
      u[46] = "\te!t9.\u0003~-`\u0006\u0012k\fvtf2Pb*j`,";
      u[47] = "PxSN\u00074\\z]\u0014lD?(D\b\u00002D|[O\\\r\\=ZN\u0003cP}E\u0003l";
      u[48] = "\u001b<].K9G>\u0006;u9 dW?\u0017?D:D/DP\u001c9H#\u001a4B*Xpu";
      u[49] = "p\u001d&4(1,\u001f}!\u0016\u0016K\u0017(5t$3ErdhXv\u0006!ao41\u0007&e\u0016";
      u[50] = "\u0018M\\\u0019w\u001d\r\u0018\u001aO\f<|\u0013C\u0019m\u0011G\fQ]}z\u0018M\\\u0019w\u001d\r\u0018\u001aO\f";
      u[51] = "R\"\u0018A4\u001f\u000e CT\n2i(\u0016@h\n\u0011zL\u0011tvVy\u0011Wk\u000b\fy\u0017\u0010\n";
      u[52] = "(SJ#\u0012Jy\u0013L%~@\u0018\u0012\u001f>\u0007BeH\u001f8@#";
      u[53] = "g4\u0017\fXB;6L\u0019fR\\`\u0002\t\u0019G51B\u000f\u001f+mn\f\b]B=?\u0011\u001ff";
      u[54] = "O6\"\u000e\u00150\u001ev$\by(\u007f)!\t\u001a>\u0003p8\u0001\u0006Y";
      u[55] = "Z%21+OYm/\u000e\u0017 \u001fv>s/B]'r\u000e";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4], false, x9.class.getClassLoader());
            u[var4] = var5;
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
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            u[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  u[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(1689089961563216L, 0L);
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
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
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
            u[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(1689089961563216L, 0L);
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
                  u[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(1689089961563216L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 205 && var8 != 'M' && var8 != 'E') {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)u[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)u[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/x9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
