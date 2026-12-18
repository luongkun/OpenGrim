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
import org.jspecify.annotations.Nullable;

public class q5 extends OB {
   private static final float Pt = 16.0F;
   private static final vQ PC;
   public final MW<od> PD;
   public final M8 P8;
   private final lt Pr;
   private @Nullable Po Pl;
   private @Nullable Is PX;
   private @Nullable Is PI;
   private @Nullable nP P9;
   private @Nullable f Pa;
   private @Nullable pD PO;
   private @Nullable od Pp;
   private boolean PU;
   private @Nullable Is Pv;
   private float[] P4;
   private od[] Pf;
   private static final long ab = odd.TU(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[87];
   private static final String[] ib = new String[87];

   public q5() {
      long var1 = ab ^ 39916494956844L;
      super();
      this.PD = new MW<>(this, d<"ä">(2290307728658767838L, var1), d<"ä">(2290161609460073531L, var1));
      this.P8 = new M8(this, false, d<"ä">(2290443738074289509L, var1));
      this.Pr = new lt(this);
      this.P4 = new float[0];
      this.Pf = new od[0];
   }

   public @Nullable Is J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/q5.ab J
      // 03: ldc2_w 132882480255938
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 115462032836663
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -1929598095143506584
      // 13: lload 1
      // 14: invokedynamic r (JJ)[I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: getfield a/q5.Pl La/Po;
      // 1d: astore 6
      // 1f: astore 5
      // 21: aload 6
      // 23: ifnonnull 34
      // 26: aconst_null
      // 27: goto 53
      // 2a: ldc2_w -1927965356646590714
      // 2d: lload 1
      // 2e: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: lload 3
      // 36: aload 6
      // 38: bipush 2
      // 39: anewarray 129
      // 3c: dup_x1
      // 3d: swap
      // 3e: bipush 1
      // 3f: swap
      // 40: aastore
      // 41: dup_x2
      // 42: dup_x2
      // 43: pop
      // 44: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47: bipush 0
      // 48: swap
      // 49: aastore
      // 4a: ldc2_w -1928500007967840745
      // 4d: lload 1
      // 4e: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: astore 7
      // 55: aload 7
      // 57: aload 5
      // 59: ifnonnull 6e
      // 5c: ifnull 6f
      // 5f: goto 6c
      // 62: ldc2_w -1927965356646590714
      // 65: lload 1
      // 66: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 7
      // 6e: areturn
      // 6f: aload 0
      // 70: aload 5
      // 72: ifnonnull 9a
      // 75: getfield a/q5.P9 La/nP;
      // 78: ifnull 99
      // 7b: goto 88
      // 7e: ldc2_w -1927965356646590714
      // 81: lload 1
      // 82: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 0
      // 89: getfield a/q5.P9 La/nP;
      // 8c: goto 9d
      // 8f: ldc2_w -1927965356646590714
      // 92: lload 1
      // 93: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 0
      // 9a: getfield a/q5.PX La/Is;
      // 9d: areturn
      // try (17 -> 21): 21 a/Pl
      // try (46 -> 50): 51 a/Pl
      // try (57 -> 62): 63 a/Pl
      // try (60 -> 70): 70 a/Pl
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q5.ab J
      // 003: ldc2_w 45125876258565
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: ldc2_w -6775010370983114637
      // 00c: lload 2
      // 00d: invokedynamic L (Ljava/lang/Object;JJ)La/Is; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012: astore 5
      // 014: ldc2_w -6773447854877300305
      // 017: lload 2
      // 018: invokedynamic r (JJ)[I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: getfield a/q5.Pl La/Po;
      // 021: astore 6
      // 023: astore 4
      // 025: aload 5
      // 027: ifnull 03c
      // 02a: aload 6
      // 02c: ifnonnull 047
      // 02f: goto 03c
      // 032: ldc2_w -6775335336478682175
      // 035: lload 2
      // 036: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: return
      // 03d: ldc2_w -6775335336478682175
      // 040: lload 2
      // 041: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 0
      // 048: getfield a/q5.Pp La/od;
      // 04b: astore 7
      // 04d: aload 4
      // 04f: ifnonnull 177
      // 052: aload 5
      // 054: aload 0
      // 055: getfield a/q5.Pv La/Is;
      // 058: if_acmpeq 142
      // 05b: goto 068
      // 05e: ldc2_w -6775335336478682175
      // 061: lload 2
      // 062: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 0
      // 069: getfield a/q5.P8 La/M8;
      // 06c: ldc2_w -6775082098248731925
      // 06f: lload 2
      // 070: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ifeq 142
      // 078: goto 085
      // 07b: ldc2_w -6775335336478682175
      // 07e: lload 2
      // 07f: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 7
      // 087: aload 4
      // 089: ifnonnull 0ab
      // 08c: goto 099
      // 08f: ldc2_w -6775335336478682175
      // 092: lload 2
      // 093: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: ifnull 142
      // 09c: goto 0a9
      // 09f: ldc2_w -6775335336478682175
      // 0a2: lload 2
      // 0a3: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 7
      // 0ab: ldc2_w -6781227442287829963
      // 0ae: lload 2
      // 0af: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: dconst_1
      // 0b5: dcmpg
      // 0b6: ifge 142
      // 0b9: aload 0
      // 0ba: getfield a/q5.PI La/Is;
      // 0bd: astore 8
      // 0bf: aload 4
      // 0c1: ifnonnull 107
      // 0c4: aload 8
      // 0c6: ifnonnull 10d
      // 0c9: goto 0d6
      // 0cc: ldc2_w -6775335336478682175
      // 0cf: lload 2
      // 0d0: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 6
      // 0d8: ldc2_w -6782139634679621122
      // 0db: lload 2
      // 0dc: invokedynamic ä (JJ)La/od; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w -6782139634679621122
      // 0e4: lload 2
      // 0e5: invokedynamic ä (JJ)La/od; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w -6775123862015511539
      // 0ed: lload 2
      // 0ee: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)La/MU; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -6775512062107855965
      // 0f6: lload 2
      // 0f7: invokedynamic r (Ljava/lang/Object;JJ)La/ny; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w -6781072487175797795
      // 0ff: lload 2
      // 100: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: astore 8
      // 107: aload 0
      // 108: aload 8
      // 10a: putfield a/q5.PI La/Is;
      // 10d: aload 1
      // 10e: fconst_0
      // 10f: fconst_0
      // 110: aload 0
      // 111: ldc2_w -6780603770463802487
      // 114: lload 2
      // 115: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 0
      // 11b: ldc2_w -6774787420467223687
      // 11e: lload 2
      // 11f: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 0
      // 125: ldc2_w -6775448539696461094
      // 128: lload 2
      // 129: invokedynamic L (Ljava/lang/Object;JJ)La/EJ; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w -6773971592776561720
      // 131: lload 2
      // 132: invokedynamic L (Ljava/lang/Object;JJ)La/G4; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 8
      // 139: ldc2_w -6781171251143549108
      // 13c: lload 2
      // 13d: invokedynamic L (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 1
      // 143: fconst_0
      // 144: fconst_0
      // 145: aload 0
      // 146: ldc2_w -6780603770463802487
      // 149: lload 2
      // 14a: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: aload 0
      // 150: ldc2_w -6774787420467223687
      // 153: lload 2
      // 154: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: aload 0
      // 15a: ldc2_w -6775448539696461094
      // 15d: lload 2
      // 15e: invokedynamic L (Ljava/lang/Object;JJ)La/EJ; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w -6773971592776561720
      // 166: lload 2
      // 167: invokedynamic L (Ljava/lang/Object;JJ)La/G4; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aload 5
      // 16e: ldc2_w -6781171251143549108
      // 171: lload 2
      // 172: invokedynamic L (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: return
      // try (16 -> 20): 21 a/Pl
      // try (18 -> 26): 26 a/Pl
      // try (33 -> 39): 40 a/Pl
      // try (35 -> 50): 51 a/Pl
      // try (44 -> 58): 59 a/Pl
      // try (55 -> 64): 65 a/Pl
      // try (79 -> 83): 84 a/Pl
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/q5.ab J
      // 03: ldc2_w 79053432783154
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 49191566859185
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w 4019620982363570072
      // 16: lload 5
      // 18: invokedynamic r (JJ)[I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 9
      // 1f: aload 0
      // 20: aload 9
      // 22: ifnonnull 8b
      // 25: getfield a/q5.Pl La/Po;
      // 28: aload 4
      // 2a: if_acmpeq 95
      // 2d: goto 3b
      // 30: ldc2_w 4021224652043830774
      // 33: lload 5
      // 35: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: aload 4
      // 3e: putfield a/q5.Pl La/Po;
      // 41: aload 0
      // 42: lload 7
      // 44: bipush 1
      // 45: anewarray 129
      // 48: dup_x2
      // 49: dup_x2
      // 4a: pop
      // 4b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e: bipush 0
      // 4f: swap
      // 50: aastore
      // 51: ldc2_w 4022438415061518590
      // 54: lload 5
      // 56: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: aload 0
      // 5c: aconst_null
      // 5d: putfield a/q5.PX La/Is;
      // 60: aload 0
      // 61: aconst_null
      // 62: putfield a/q5.PI La/Is;
      // 65: aload 0
      // 66: aconst_null
      // 67: putfield a/q5.Pv La/Is;
      // 6a: aload 0
      // 6b: sipush 28644
      // 6e: ldc2_w 2146467013585249745
      // 71: lload 5
      // 73: lxor
      // 74: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: putfield a/q5.PU Z
      // 7c: aload 0
      // 7d: goto 8b
      // 80: ldc2_w 4021224652043830774
      // 83: lload 5
      // 85: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: ldc2_w 4020832815391274343
      // 8e: lload 5
      // 90: invokedynamic L (Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: return
      // try (14 -> 20): 21 a/Pl
      // try (17 -> 59): 60 a/Pl
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q5.ab J
      // 003: ldc2_w 15340857799908
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 111405151927705
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: aload 0
      // 014: ldc 16.0
      // 016: fload 1
      // 017: fload 2
      // 018: invokestatic java/lang/Math.clamp (FFF)F
      // 01b: ldc 16.0
      // 01d: fload 3
      // 01e: fload 4
      // 020: invokestatic java/lang/Math.clamp (FFF)F
      // 023: ldc2_w -9078025458361824860
      // 026: lload 5
      // 028: invokedynamic L (Ljava/lang/Object;FFJJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ldc2_w -9070594993670190514
      // 030: lload 5
      // 032: invokedynamic r (JJ)[I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: bipush 0
      // 038: istore 10
      // 03a: astore 9
      // 03c: iload 10
      // 03e: aload 0
      // 03f: ldc2_w -9071470807004966640
      // 042: lload 5
      // 044: invokedynamic L (Ljava/lang/Object;JJ)I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: if_icmpge 087
      // 04c: aload 0
      // 04d: aload 9
      // 04f: ifnonnull 088
      // 052: iload 10
      // 054: ldc2_w -9072088795701952489
      // 057: lload 5
      // 059: invokedynamic L (Ljava/lang/Object;IJJ)La/OB; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: astore 11
      // 060: aload 9
      // 062: aload 11
      // 064: fconst_0
      // 065: fconst_0
      // 066: fconst_0
      // 067: fconst_0
      // 068: ldc2_w -9070352362722827045
      // 06b: lload 5
      // 06d: invokedynamic L (Ljava/lang/Object;FFFFJJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 0
      // 073: aload 11
      // 075: fconst_0
      // 076: fconst_0
      // 077: ldc2_w -9071823884347675915
      // 07a: lload 5
      // 07c: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iinc 10 1
      // 084: ifnull 03c
      // 087: aload 0
      // 088: getfield a/q5.PU Z
      // 08b: dup
      // 08c: istore 12
      // 08e: aload 9
      // 090: ifnonnull 0db
      // 093: ifeq 0bc
      // 096: goto 0a4
      // 099: ldc2_w -9072492026737758176
      // 09c: lload 5
      // 09e: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: iload 12
      // 0a6: sipush 20440
      // 0a9: ldc2_w 4187956361375952948
      // 0ac: lload 5
      // 0ae: lxor
      // 0af: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ixor
      // 0b5: istore 13
      // 0b7: aload 9
      // 0b9: ifnull 17f
      // 0bc: iload 12
      // 0be: sipush 30123
      // 0c1: ldc2_w 8617053572866607693
      // 0c4: lload 5
      // 0c6: lxor
      // 0c7: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ixor
      // 0cd: goto 0db
      // 0d0: ldc2_w -9072492026737758176
      // 0d3: lload 5
      // 0d5: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: istore 13
      // 0dd: aload 9
      // 0df: ifnull 17f
      // 0e2: aload 0
      // 0e3: getfield a/q5.PD La/MW;
      // 0e6: ldc2_w -9077234680020691502
      // 0e9: lload 5
      // 0eb: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: checkcast a/od
      // 0f3: aload 0
      // 0f4: getfield a/q5.Pp La/od;
      // 0f7: ldc2_w -9077955235434901403
      // 0fa: lload 5
      // 0fc: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: dup
      // 102: aload 9
      // 104: ifnonnull 150
      // 107: goto 115
      // 10a: ldc2_w -9072492026737758176
      // 10d: lload 5
      // 10f: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: istore 12
      // 117: ifne 132
      // 11a: iload 12
      // 11c: sipush 24002
      // 11f: ldc2_w 2503683438107435557
      // 122: lload 5
      // 124: lxor
      // 125: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ixor
      // 12b: istore 13
      // 12d: aload 9
      // 12f: ifnull 17f
      // 132: iload 12
      // 134: sipush 29554
      // 137: ldc2_w 8373341680627944599
      // 13a: lload 5
      // 13c: lxor
      // 13d: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: goto 150
      // 145: ldc2_w -9072492026737758176
      // 148: lload 5
      // 14a: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: ixor
      // 151: istore 13
      // 153: aload 9
      // 155: ifnull 17f
      // 158: aload 0
      // 159: aload 0
      // 15a: getfield a/q5.PU Z
      // 15d: lload 7
      // 15f: bipush 2
      // 160: anewarray 129
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 1
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x1
      // 16d: swap
      // 16e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 171: bipush 0
      // 172: swap
      // 173: aastore
      // 174: ldc2_w -9077377675317705321
      // 177: lload 5
      // 179: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: return
      // 17f: iload 13
      // 181: iload 12
      // 183: ixor
      // 184: sipush 20440
      // 187: ldc2_w 4187956361375952948
      // 18a: lload 5
      // 18c: lxor
      // 18d: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ixor
      // 193: tableswitch 29 0 3 -177 -21 -59 -59
      // 1b0: aconst_null
      // 1b1: athrow
      // try (64 -> 67): 68 a/Pl
      // try (80 -> 89): 90 a/Pl
      // try (95 -> 111): 112 a/Pl
      // try (126 -> 134): 135 a/Pl
   }

   private @Nullable Is U(Object[] param1) {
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
      // 00c: getstatic a/q5.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w -7205897331109784657
      // 015: lload 2
      // 016: invokedynamic r (JJ)[I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: bipush 0
      // 01c: istore 6
      // 01e: astore 5
      // 020: aload 0
      // 021: getfield a/q5.Pv La/Is;
      // 024: ifnull 035
      // 027: bipush 1
      // 028: goto 036
      // 02b: ldc2_w -7207641807006111295
      // 02e: lload 2
      // 02f: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: bipush 0
      // 036: istore 7
      // 038: bipush 0
      // 039: istore 8
      // 03b: iload 8
      // 03d: aload 0
      // 03e: ldc2_w -7207186320345888527
      // 041: lload 2
      // 042: invokedynamic L (Ljava/lang/Object;JJ)I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: if_icmpge 148
      // 04a: aload 0
      // 04b: iload 8
      // 04d: ldc2_w -7207958249092654602
      // 050: lload 2
      // 051: invokedynamic L (Ljava/lang/Object;IJJ)La/OB; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: astore 10
      // 058: aload 5
      // 05a: lconst_1
      // 05b: lload 2
      // 05c: lcmp
      // 05d: ifge 145
      // 060: ifnonnull 143
      // 063: aload 10
      // 065: instanceof a/qn
      // 068: aload 5
      // 06a: ifnonnull 150
      // 06d: goto 07a
      // 070: ldc2_w -7207641807006111295
      // 073: lload 2
      // 074: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: ifeq 140
      // 07d: goto 08a
      // 080: ldc2_w -7207641807006111295
      // 083: lload 2
      // 084: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 10
      // 08c: checkcast a/qn
      // 08f: astore 9
      // 091: aload 9
      // 093: ldc2_w -7207493226618139051
      // 096: lload 2
      // 097: invokedynamic Y (Ljava/lang/Object;JJ)La/Mk; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w -7214366418532376591
      // 09f: lload 2
      // 0a0: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: fconst_0
      // 0a6: fconst_1
      // 0a7: invokestatic java/lang/Math.clamp (FFF)F
      // 0aa: fstore 10
      // 0ac: iload 7
      // 0ae: iload 6
      // 0b0: aload 5
      // 0b2: ifnonnull 0f9
      // 0b5: aload 0
      // 0b6: getfield a/q5.P4 [F
      // 0b9: arraylength
      // 0ba: if_icmpge 139
      // 0bd: goto 0ca
      // 0c0: ldc2_w -7207641807006111295
      // 0c3: lload 2
      // 0c4: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: lconst_1
      // 0cc: lload 2
      // 0cd: lcmp
      // 0ce: ifgt 0fd
      // 0d1: aload 5
      // 0d3: ifnonnull 0fd
      // 0d6: goto 0e3
      // 0d9: ldc2_w -7207641807006111295
      // 0dc: lload 2
      // 0dd: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: getfield a/q5.P4 [F
      // 0e6: iload 6
      // 0e8: faload
      // 0e9: fload 10
      // 0eb: fcmpl
      // 0ec: goto 0f9
      // 0ef: ldc2_w -7207641807006111295
      // 0f2: lload 2
      // 0f3: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: ifne 139
      // 0fc: aload 0
      // 0fd: getfield a/q5.Pf [La/od;
      // 100: iload 6
      // 102: aaload
      // 103: aload 9
      // 105: ldc2_w -7206129926441009713
      // 108: lload 2
      // 109: invokedynamic Y (Ljava/lang/Object;JJ)La/MW; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w -7212963121095472077
      // 111: lload 2
      // 112: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w -7213121009973507708
      // 11a: lload 2
      // 11b: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 5
      // 122: ifnonnull 136
      // 125: ifeq 139
      // 128: goto 135
      // 12b: ldc2_w -7207641807006111295
      // 12e: lload 2
      // 12f: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: bipush 1
      // 136: goto 13a
      // 139: bipush 0
      // 13a: iand
      // 13b: istore 7
      // 13d: iinc 6 1
      // 140: iinc 8 1
      // 143: aload 5
      // 145: ifnull 03b
      // 148: lload 2
      // 149: lconst_1
      // 14a: lcmp
      // 14b: iflt 143
      // 14e: iload 6
      // 150: dup
      // 151: istore 13
      // 153: aload 5
      // 155: ifnonnull 1a2
      // 158: ifne 185
      // 15b: goto 168
      // 15e: ldc2_w -7207641807006111295
      // 161: lload 2
      // 162: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: iload 13
      // 16a: lload 2
      // 16b: lconst_1
      // 16c: lcmp
      // 16d: ifle 195
      // 170: sipush 10752
      // 173: ldc2_w 1168878668428397568
      // 176: lload 2
      // 177: lxor
      // 178: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ixor
      // 17e: istore 14
      // 180: aload 5
      // 182: ifnull 43d
      // 185: iload 13
      // 187: sipush 15344
      // 18a: ldc2_w 3179250107935415804
      // 18d: lload 2
      // 18e: lxor
      // 18f: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ixor
      // 195: goto 1a2
      // 198: ldc2_w -7207641807006111295
      // 19b: lload 2
      // 19c: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: istore 14
      // 1a4: ldc2_w 8161211471394606957
      // 1a7: lload 2
      // 1a8: lcmp
      // 1a9: iflt 1b1
      // 1ac: aload 5
      // 1ae: ifnull 43d
      // 1b1: aconst_null
      // 1b2: areturn
      // 1b3: ldc2_w -7207641807006111295
      // 1b6: lload 2
      // 1b7: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: iload 7
      // 1bf: lload 2
      // 1c0: lconst_1
      // 1c1: lcmp
      // 1c2: iflt 1d3
      // 1c5: aload 5
      // 1c7: ifnonnull 212
      // 1ca: dup
      // 1cb: lload 2
      // 1cc: lconst_0
      // 1cd: lcmp
      // 1ce: ifle 204
      // 1d1: istore 13
      // 1d3: ifeq 1f5
      // 1d6: iload 13
      // 1d8: sipush 10026
      // 1db: ldc2_w -6106591384359713594
      // 1de: lload 2
      // 1df: lcmp
      // 1e0: ifgt 44f
      // 1e3: ldc2_w 2363605816953356581
      // 1e6: lload 2
      // 1e7: lxor
      // 1e8: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: ixor
      // 1ee: istore 14
      // 1f0: aload 5
      // 1f2: ifnull 43d
      // 1f5: iload 13
      // 1f7: sipush 8274
      // 1fa: ldc2_w 8837218752711378524
      // 1fd: lload 2
      // 1fe: lxor
      // 1ff: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ixor
      // 205: goto 212
      // 208: ldc2_w -7207641807006111295
      // 20b: lload 2
      // 20c: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: athrow
      // 212: istore 14
      // 214: aload 5
      // 216: ifnull 43d
      // 219: iload 6
      // 21b: aload 5
      // 21d: ifnonnull 279
      // 220: goto 22d
      // 223: ldc2_w -7207641807006111295
      // 226: lload 2
      // 227: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: athrow
      // 22d: aload 0
      // 22e: getfield a/q5.P4 [F
      // 231: arraylength
      // 232: lconst_1
      // 233: lload 2
      // 234: lcmp
      // 235: ifgt 26b
      // 238: swap
      // 239: dup_x1
      // 23a: istore 13
      // 23c: if_icmpne 25c
      // 23f: iload 13
      // 241: sipush 14485
      // 244: ldc2_w 4502770095197183632
      // 247: lload 2
      // 248: lxor
      // 249: lload 2
      // 24a: lconst_1
      // 24b: lcmp
      // 24c: iflt 44a
      // 24f: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ixor
      // 255: istore 14
      // 257: aload 5
      // 259: ifnull 43d
      // 25c: iload 13
      // 25e: sipush 30391
      // 261: ldc2_w 5202056293927850164
      // 264: lload 2
      // 265: lxor
      // 266: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: ixor
      // 26c: goto 279
      // 26f: ldc2_w -7207641807006111295
      // 272: lload 2
      // 273: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: istore 14
      // 27b: aload 5
      // 27d: ifnull 43d
      // 280: aload 0
      // 281: getfield a/q5.Pv La/Is;
      // 284: areturn
      // 285: aload 0
      // 286: iload 6
      // 288: newarray 6
      // 28a: putfield a/q5.P4 [F
      // 28d: aload 0
      // 28e: iload 6
      // 290: anewarray 105
      // 293: putfield a/q5.Pf [La/od;
      // 296: bipush 0
      // 297: istore 8
      // 299: bipush 0
      // 29a: istore 9
      // 29c: iload 9
      // 29e: aload 0
      // 29f: ldc2_w -7207186320345888527
      // 2a2: lload 2
      // 2a3: invokedynamic L (Ljava/lang/Object;JJ)I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: if_icmpge 33b
      // 2ab: aload 0
      // 2ac: iload 9
      // 2ae: ldc2_w -7207958249092654602
      // 2b1: lload 2
      // 2b2: invokedynamic L (Ljava/lang/Object;IJJ)La/OB; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: astore 11
      // 2b9: aload 5
      // 2bb: lload 2
      // 2bc: lconst_1
      // 2bd: lcmp
      // 2be: iflt 338
      // 2c1: ifnonnull 336
      // 2c4: aload 11
      // 2c6: instanceof a/qn
      // 2c9: aload 5
      // 2cb: ifnonnull 33d
      // 2ce: goto 2db
      // 2d1: ldc2_w -7207641807006111295
      // 2d4: lload 2
      // 2d5: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: athrow
      // 2db: ifeq 333
      // 2de: goto 2eb
      // 2e1: ldc2_w -7207641807006111295
      // 2e4: lload 2
      // 2e5: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: athrow
      // 2eb: aload 11
      // 2ed: checkcast a/qn
      // 2f0: astore 10
      // 2f2: aload 0
      // 2f3: getfield a/q5.P4 [F
      // 2f6: iload 8
      // 2f8: aload 10
      // 2fa: ldc2_w -7207493226618139051
      // 2fd: lload 2
      // 2fe: invokedynamic Y (Ljava/lang/Object;JJ)La/Mk; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: ldc2_w -7214366418532376591
      // 306: lload 2
      // 307: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: fconst_0
      // 30d: fconst_1
      // 30e: invokestatic java/lang/Math.clamp (FFF)F
      // 311: fastore
      // 312: aload 0
      // 313: getfield a/q5.Pf [La/od;
      // 316: iload 8
      // 318: iinc 8 1
      // 31b: aload 10
      // 31d: ldc2_w -7206129926441009713
      // 320: lload 2
      // 321: invokedynamic Y (Ljava/lang/Object;JJ)La/MW; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: ldc2_w -7212963121095472077
      // 329: lload 2
      // 32a: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: checkcast a/od
      // 332: aastore
      // 333: iinc 9 1
      // 336: aload 5
      // 338: ifnull 29c
      // 33b: iload 6
      // 33d: anewarray 369
      // 340: astore 9
      // 342: bipush 0
      // 343: istore 10
      // 345: iload 10
      // 347: iload 6
      // 349: if_icmpge 376
      // 34c: aload 9
      // 34e: aload 5
      // 350: ifnonnull 378
      // 353: iload 10
      // 355: iload 10
      // 357: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35a: aastore
      // 35b: aload 5
      // 35d: iinc 10 1
      // 360: ifnull 345
      // 363: lconst_1
      // 364: lload 2
      // 365: lcmp
      // 366: ifge 34c
      // 369: goto 376
      // 36c: ldc2_w -7207641807006111295
      // 36f: lload 2
      // 370: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: athrow
      // 376: aload 9
      // 378: aload 0
      // 379: invokedynamic compare (La/q5;)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, a/q5.lambda$gradient$0 (Ljava/lang/Integer;Ljava/lang/Integer;)I, (Ljava/lang/Integer;Ljava/lang/Integer;)I ]
      // 37e: invokestatic java/util/Arrays.sort ([Ljava/lang/Object;Ljava/util/Comparator;)V
      // 381: bipush 2
      // 382: iload 6
      // 384: invokestatic java/lang/Math.max (II)I
      // 387: anewarray 105
      // 38a: astore 10
      // 38c: aload 10
      // 38e: arraylength
      // 38f: newarray 6
      // 391: astore 11
      // 393: bipush 0
      // 394: istore 12
      // 396: iload 12
      // 398: iload 6
      // 39a: if_icmpge 3f3
      // 39d: aload 10
      // 39f: iload 12
      // 3a1: aload 0
      // 3a2: getfield a/q5.Pf [La/od;
      // 3a5: aload 9
      // 3a7: iload 12
      // 3a9: aaload
      // 3aa: invokevirtual java/lang/Integer.intValue ()I
      // 3ad: aaload
      // 3ae: ldc2_w 255.0
      // 3b1: ldc2_w -7212786556335798191
      // 3b4: lload 2
      // 3b5: invokedynamic L (Ljava/lang/Object;DJJ)La/od; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: aastore
      // 3bb: lload 2
      // 3bc: lconst_1
      // 3bd: lcmp
      // 3be: ifle 3d8
      // 3c1: aload 11
      // 3c3: iload 12
      // 3c5: aload 5
      // 3c7: ifnonnull 416
      // 3ca: aload 0
      // 3cb: getfield a/q5.P4 [F
      // 3ce: aload 9
      // 3d0: iload 12
      // 3d2: aaload
      // 3d3: invokevirtual java/lang/Integer.intValue ()I
      // 3d6: faload
      // 3d7: fastore
      // 3d8: aload 5
      // 3da: iinc 12 1
      // 3dd: ifnull 396
      // 3e0: lload 2
      // 3e1: lconst_0
      // 3e2: lcmp
      // 3e3: iflt 3c1
      // 3e6: goto 3f3
      // 3e9: ldc2_w -7207641807006111295
      // 3ec: lload 2
      // 3ed: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: athrow
      // 3f3: iload 6
      // 3f5: bipush 1
      // 3f6: if_icmpne 418
      // 3f9: aload 10
      // 3fb: bipush 1
      // 3fc: aload 10
      // 3fe: bipush 0
      // 3ff: aaload
      // 400: aastore
      // 401: aload 11
      // 403: bipush 0
      // 404: fconst_0
      // 405: fastore
      // 406: aload 11
      // 408: bipush 1
      // 409: goto 416
      // 40c: ldc2_w -7207641807006111295
      // 40f: lload 2
      // 410: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: athrow
      // 416: fconst_1
      // 417: fastore
      // 418: aload 0
      // 419: aload 1
      // 41a: bipush 1
      // 41b: aaload
      // 41c: checkcast a/Po
      // 41f: aload 10
      // 421: aload 11
      // 423: ldc2_w -7206313998792170626
      // 426: lload 2
      // 427: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)La/MU; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: ldc2_w -7213454755222619683
      // 42f: lload 2
      // 430: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: putfield a/q5.Pv La/Is;
      // 438: aload 0
      // 439: getfield a/q5.Pv La/Is;
      // 43c: areturn
      // 43d: iload 14
      // 43f: iload 13
      // 441: ixor
      // 442: sipush 8274
      // 445: ldc2_w 8837218752711378524
      // 448: lload 2
      // 449: lxor
      // 44a: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: ixor
      // 450: tableswitch 40 0 5 -459 -659 -459 -671 -567 -464
      // 478: aconst_null
      // 479: athrow
      // try (18 -> 23): 23 a/Pl
      // try (43 -> 53): 54 a/Pl
      // try (49 -> 59): 60 a/Pl
      // try (78 -> 86): 87 a/Pl
      // try (82 -> 98): 99 a/Pl
      // try (91 -> 108): 109 a/Pl
      // try (115 -> 131): 132 a/Pl
      // try (152 -> 155): 156 a/Pl
      // try (172 -> 181): 182 a/Pl
      // try (191 -> 195): 195 a/Pl
      // try (225 -> 234): 235 a/Pl
      // try (240 -> 245): 246 a/Pl
      // try (273 -> 282): 283 a/Pl
      // try (317 -> 327): 328 a/Pl
      // try (323 -> 333): 334 a/Pl
      // try (379 -> 389): 394 a/Pl
      // try (416 -> 449): 454 a/Pl
      // try (458 -> 473): 474 a/Pl
   }

   @Override
   public void i(cJ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/q5.ab J
      // 03: ldc2_w 29063967736473
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: ldc2_w -5442273440501103414
      // 0c: lload 2
      // 0d: invokedynamic L (Ljava/lang/Object;JJ)La/f; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12: astore 4
      // 14: aload 4
      // 16: ifnull 49
      // 19: aload 0
      // 1a: getfield a/q5.P9 La/nP;
      // 1d: ifnull 49
      // 20: goto 2d
      // 23: ldc2_w -5447914033680005539
      // 26: lload 2
      // 27: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 4
      // 2f: aload 0
      // 30: getfield a/q5.Pr La/lt;
      // 33: ldc2_w -5441840590965287928
      // 36: lload 2
      // 37: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: goto 49
      // 3f: ldc2_w -5447914033680005539
      // 42: lload 2
      // 43: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: return
      // try (9 -> 14): 15 a/Pl
      // try (11 -> 25): 26 a/Pl
   }

   private void f(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/q5.ab J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 97542087763214
      // 022: lxor
      // 023: lstore 5
      // 025: pop2
      // 026: ldc2_w -8541081129642426073
      // 029: lload 2
      // 02a: invokedynamic r (JJ)[I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 0
      // 030: getfield a/q5.Pl La/Po;
      // 033: astore 8
      // 035: astore 7
      // 037: aload 8
      // 039: aload 7
      // 03b: ifnonnull 05c
      // 03e: ifnonnull 04f
      // 041: goto 04e
      // 044: ldc2_w -8542987028059489463
      // 047: lload 2
      // 048: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: return
      // 04f: aload 0
      // 050: getfield a/q5.PD La/MW;
      // 053: ldc2_w -8543872508652708165
      // 056: lload 2
      // 057: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: checkcast a/od
      // 05f: astore 9
      // 061: aload 7
      // 063: aload 0
      // 064: aload 9
      // 066: putfield a/q5.Pp La/od;
      // 069: aload 0
      // 06a: sipush 9132
      // 06d: ldc2_w 6118148615368169253
      // 070: lload 2
      // 071: lxor
      // 072: invokedynamic v (IJ)I bsm=a/q5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: putfield a/q5.PU Z
      // 07a: aload 9
      // 07c: ldc2_w -8542526441140667839
      // 07f: lload 2
      // 080: invokedynamic r (Ljava/lang/Object;JJ)La/Wi; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: astore 10
      // 087: aload 0
      // 088: aload 10
      // 08a: putfield a/q5.PO La/pD;
      // 08d: aload 0
      // 08e: ldc2_w -8543554788715619661
      // 091: lload 2
      // 092: invokedynamic L (Ljava/lang/Object;JJ)La/f; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: astore 11
      // 099: ifnonnull 100
      // 09c: aload 11
      // 09e: ifnull 0c9
      // 0a1: goto 0ae
      // 0a4: ldc2_w -8542987028059489463
      // 0a7: lload 2
      // 0a8: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 11
      // 0b0: ldc2_w -8543665494563993511
      // 0b3: lload 2
      // 0b4: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ifeq 101
      // 0bc: goto 0c9
      // 0bf: ldc2_w -8542987028059489463
      // 0c2: lload 2
      // 0c3: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: lload 5
      // 0cc: bipush 1
      // 0cd: anewarray 129
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: ldc2_w -8543919589203691967
      // 0dc: lload 2
      // 0dd: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 0
      // 0e3: aload 8
      // 0e5: aload 10
      // 0e7: ldc2_w -8544225252211594411
      // 0ea: lload 2
      // 0eb: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: putfield a/q5.PX La/Is;
      // 0f3: goto 100
      // 0f6: ldc2_w -8542987028059489463
      // 0f9: lload 2
      // 0fa: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: return
      // 101: aload 0
      // 102: getfield a/q5.P9 La/nP;
      // 105: astore 12
      // 107: ldc2_w 2079108070610621229
      // 10a: lload 2
      // 10b: lcmp
      // 10c: ifle 114
      // 10f: aload 7
      // 111: ifnonnull 196
      // 114: aload 12
      // 116: ifnull 14e
      // 119: goto 126
      // 11c: ldc2_w -8542987028059489463
      // 11f: lload 2
      // 120: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: aload 7
      // 129: ifnonnull 191
      // 12c: goto 139
      // 12f: ldc2_w -8542987028059489463
      // 132: lload 2
      // 133: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: getfield a/q5.Pa La/f;
      // 13c: aload 11
      // 13e: if_acmpeq 197
      // 141: goto 14e
      // 144: ldc2_w -8542987028059489463
      // 147: lload 2
      // 148: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 0
      // 14f: lload 5
      // 151: bipush 1
      // 152: anewarray 129
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w -8543919589203691967
      // 161: lload 2
      // 162: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 0
      // 168: aload 8
      // 16a: aload 10
      // 16c: aload 11
      // 16e: ldc2_w -8542916395594977668
      // 171: lload 2
      // 172: invokedynamic L (Ljava/lang/Object;JJ)La/vZ; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc2_w -8543317626307564356
      // 17a: lload 2
      // 17b: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/nP; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: putfield a/q5.P9 La/nP;
      // 183: aload 0
      // 184: goto 191
      // 187: ldc2_w -8542987028059489463
      // 18a: lload 2
      // 18b: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: aload 11
      // 193: putfield a/q5.Pa La/f;
      // 196: return
      // 197: iload 4
      // 199: ifeq 1cd
      // 19c: aload 12
      // 19e: aload 10
      // 1a0: getstatic a/q5.PC La/vQ;
      // 1a3: ldc2_w -8545523923993360427
      // 1a6: lload 2
      // 1a7: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: aload 7
      // 1ae: aload 11
      // 1b0: aload 0
      // 1b1: getfield a/q5.Pr La/lt;
      // 1b4: ldc2_w -8543720658076735204
      // 1b7: lload 2
      // 1b8: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ifnull 1e7
      // 1c0: goto 1cd
      // 1c3: ldc2_w -8542987028059489463
      // 1c6: lload 2
      // 1c7: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: aload 12
      // 1cf: aload 10
      // 1d1: ldc2_w -8544252659317460741
      // 1d4: lload 2
      // 1d5: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: goto 1e7
      // 1dd: ldc2_w -8542987028059489463
      // 1e0: lload 2
      // 1e1: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: return
      // try (31 -> 35): 36 a/Pl
      // try (72 -> 75): 76 a/Pl
      // try (73 -> 85): 86 a/Pl
      // try (80 -> 111): 112 a/Pl
      // try (124 -> 128): 129 a/Pl
      // try (126 -> 136): 137 a/Pl
      // try (133 -> 144): 145 a/Pl
      // try (141 -> 175): 176 a/Pl
      // try (183 -> 199): 200 a/Pl
      // try (185 -> 209): 210 a/Pl
   }

   private void V(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/q5.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -2699353766693023015
      // 15: lload 2
      // 16: invokedynamic r (JJ)[I bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/q5.P9 La/nP;
      // 23: astore 5
      // 25: ifnonnull 5c
      // 28: aload 5
      // 2a: ifnull 57
      // 2d: goto 3a
      // 30: ldc2_w -2697878872471951177
      // 33: lload 2
      // 34: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: ldc2_w -2699436382361115960
      // 3f: lload 2
      // 40: invokedynamic L (Ljava/lang/Object;JJ)V bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 0
      // 46: aconst_null
      // 47: putfield a/q5.P9 La/nP;
      // 4a: goto 57
      // 4d: ldc2_w -2697878872471951177
      // 50: lload 2
      // 51: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/q5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 0
      // 58: aconst_null
      // 59: putfield a/q5.Pa La/f;
      // 5c: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 35): 36 a/Pl
   }

   static {
      long var18 = ab ^ 20570391642793L;
      c();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[12];
      int var10 = 0;
      String var11 = "J\u0083ëÒ¦óQ\u00981«\tFÖ\u0016âEì\u008dwº¼\tÔ\u0011òN\u001eÃ\u001cÃE5v5u\u009d«YÅ§I@\u001eé\u0003Ë\u008d©\"5\u00169³\u001fiÈ;Ç)·©D¿\u008cß''R\u001cû`n\u0092\u0083«a\u0082.r=";
      int var12 = "J\u0083ëÒ¦óQ\u00981«\tFÖ\u0016âEì\u008dwº¼\tÔ\u0011òN\u001eÃ\u001cÃE5v5u\u009d«YÅ§I@\u001eé\u0003Ë\u008d©\"5\u00169³\u001fiÈ;Ç)·©D¿\u008cß''R\u001cû`n\u0092\u0083«a\u0082.r="
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     bb = var13;
                     db = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -2928404072348025404L;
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
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     PC = d<"r">(var0, d<"ä">(-5454515442762621557L, var18), -5455050889096510363L, var18);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "\u0094á7j\u0098py\u0085-\u008e&Ý?_\u0007Þ";
                  var12 = "\u0094á7j\u0098py\u0085-\u008e&Ý?_\u0007Þ".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32240;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/q5", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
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
         throw new RuntimeException("a/q5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 9;
         case 1 -> 55;
         case 2 -> 27;
         case 3 -> 41;
         case 4 -> 25;
         case 5 -> 52;
         case 6 -> 20;
         case 7 -> 46;
         case 8 -> 11;
         case 9 -> 43;
         case 10 -> 26;
         case 11 -> 47;
         case 12 -> 63;
         case 13 -> 35;
         case 14 -> 60;
         case 15 -> 54;
         case 16 -> 12;
         case 17 -> 23;
         case 18 -> 14;
         case 19 -> 34;
         case 20 -> 19;
         case 21 -> 2;
         case 22 -> 10;
         case 23 -> 5;
         case 24 -> 61;
         case 25 -> 56;
         case 26 -> 49;
         case 27 -> 18;
         case 28 -> 0;
         case 29 -> 57;
         case 30 -> 1;
         case 31 -> 22;
         case 32 -> 40;
         case 33 -> 30;
         case 34 -> 21;
         case 35 -> 42;
         case 36 -> 53;
         case 37 -> 15;
         case 38 -> 16;
         case 39 -> 37;
         case 40 -> 50;
         case 41 -> 45;
         case 42 -> 31;
         case 43 -> 29;
         case 44 -> 13;
         case 45 -> 36;
         case 46 -> 32;
         case 47 -> 48;
         case 48 -> 44;
         case 49 -> 8;
         case 50 -> 59;
         case 51 -> 7;
         case 52 -> 39;
         case 53 -> 62;
         case 54 -> 4;
         case 55 -> 38;
         case 56 -> 3;
         case 57 -> 28;
         case 58 -> 33;
         case 59 -> 58;
         case 60 -> 24;
         case 61 -> 6;
         case 62 -> 17;
         default -> 51;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "&%Dk";
      gb[1] = int.class;
      ib[1] = "java/lang/Integer";
      gb[2] = "\u001f4\u0003\u0000";
      gb[3] = "T ";
      gb[4] = float.class;
      ib[4] = "java/lang/Float";
      gb[5] = void.class;
      ib[5] = "java/lang/Void";
      gb[6] = "\b!v\u0014";
      gb[7] = "qO1\u0003Siz@ L2gqK$\u0016";
      gb[8] = boolean.class;
      ib[8] = "java/lang/Boolean";
      gb[9] = "duhP";
      gb[10] = "`rX\b";
      gb[11] = "R~F ,\u007f'^M/=0FPF$9j2";
      gb[12] = "\"\u001dB\u0014";
      gb[13] = "5\u00153\n";
      gb[14] = "yvf\u001b";
      gb[15] = "Qj%w\u001ct$J.x\r;ED%s\ta1";
      gb[16] = "o`?\u0004";
      gb[17] = "\u001aA\u000f\u0018";
      gb[18] = "Ci\u0007\u000e";
      gb[19] = "^WGC";
      gb[20] = "*@H";
      gb[21] = "UUN|";
      gb[22] = "<+\u001bw";
      gb[23] = "BF\u0007";
      gb[24] = "im,\u000e";
      gb[25] = "<q-|";
      gb[26] = "(['8";
      gb[27] = double.class;
      ib[27] = "java/lang/Double";
      gb[28] = "Y&J\u001f";
      gb[29] = "\u000b6!(";
      gb[30] = "x\u0015A=";
      gb[31] = "\r)\"{";
      gb[32] = "\u0012\r\u0015\u0012";
      gb[33] = long.class;
      ib[33] = "java/lang/Long";
      gb[34] = "\u000b[5\"";
      gb[35] = "BpI`";
      gb[36] = "9\u001a\u0003\u0015";
      gb[37] = "\r\u0012m8\fAx2f7\u001d\u000e\u0019<m<\u0019Tm";
      gb[38] = "tv\u001cc\u001d5\u0014";
      gb[39] = "|]";
      gb[40] = "0z|:";
      gb[41] = "\u0003?O@";
      gb[42] = "\u0004X5-5\\LX3,Sl=\u001dr<*DSN(}2-";
      gb[43] = "\nI\u0016\u0013\\r\u001d\u0014M\u001b`&f\u0016KO\u001e'W\u0014\u001c\u001c]K";
      gb[44] = "-\u0006G\u0011\f0,\u0015\u0006O5\u0007\u001c\u0011W\u001aP$r\u0015^NS_f\u0006Q\u001dT=g\u0004\u0007\u00115=rWN\u0002W.u\u0015N\u007f";
      gb[45] = "N\bCyl=W\tT;\u0013t.WL>y}LO\u0016'z\f";
      gb[46] = "X\u001d\\ap:\u001cG\u000bf\u0014B_w\u0002r%<B\u0017^%p`";
      gb[47] = "Iz3r5$\u001che7O;w/#t%\u007f\u001awaiwAMi aq,\u0015+=3O{\u000bj55\"#Iwg\u000bu=\b\u007faf-\u007f\u0015-_0(\u007f\tyn2\u007f,J\u0015";
      gb[48] = "zI\u0004GTjsKLY(\u001f\u0017H\u0005Y\u00122n_F\u0012Y[";
      gb[49] = ",\u0003]\u001d(Fp\u001c\u000e~>'wZ\b\u000f;@%\u001e\u001f\u001eW\u0018r\u0005\u001c\u00120J6\u0012\r~";
      gb[50] = "\u0003;\u001b674\u0002(Zh\u000e\u00142iT20j[(R?i[\u000ej\u0001f?2Ol\f?\u000e9\\j\u0012%l*[(\u0012X";
      gb[51] = "#d\u000e\u0007O(g>Y\u0000+P\u0000\u000e\u001b\u001fR,8d[GQb";
      gb[52] = "_`q\u007f\u000e\u0011\u0003\u007f\"\u001c2pJ2=#JIVy~\u001cO\u001fWz;y\u001a\r\u0001?A";
      gb[53] = "\t\u0017g_e7\u0007\u000e\"^\u0006|c\u0019pOtb\tC%Sh\f\u000e\u000bn\u0019ou\u0019H%R\u0006`\u0007H|\u001f?wZ\u0013t#";
      gb[54] = ".G\r\u0001EbrX^ba\u0003*\u001bRYE23\u001aE\u001b:";
      gb[55] = "\u0015y\u000e6b\"\u0014jOh[\u0001$|\u00104)#N&E(5MG+\u000e& =\u001bvC8[";
      gb[56] = "v\u0013=\u0006lB*\fneR#,\u001fa\u001ciFy\r7Y\u0013\u0019n\u000fg[~A,\u00125e)_m\u001a3\bq\u001dpH\r^t\u001dl\u001c<\\#N/p";
      gb[57] = "az\u0016W\u0004\u0013=eE4\u0000r?eY^E\u001fg'D\f{";
      gb[58] = "\u0014\u0016-H\u0015hH\t~+7\t\tL!\u001b\u0018y\u0000D&Pjb\u0015\u0011~\u0015[u\u001a\u0011s+";
      gb[59] = "ITc6.\u0010\u0015K0U\u000eq\u0016Pm+=@\u0014\u0007>hQ";
      gb[60] = "Go:\u0011?\u0012\u001bpir\u0002sHin\u0011~B_fn\u001c@";
      gb[61] = "\u000ecJ2\u0019\u0017\u0005u[0a4j3Jm\u0010\u0014\u0005t\fj\u001fi";
      gb[62] = "\u0014\u0002'AhH\u0015\u0011f\u001fQ\\%PhEo\u0016L\u0011nH6'LT)J+]\u001a\u0015%\u0017Q";
      gb[63] = "%\u0005\u0003:\u00048y\u001aPY\u000bY0WOf@`,\u001c\fY";
      gb[64] = "b Y\u0000\u000b|>?\nc5\u001d<?\u0016\tJpd}\u000b[t'z<\u0003]\u0019\u007f8!QcOz8=\u0005RM-k~i";
      gb[65] = "?Y\fuH\u0001)\u0012\u0000(8\u001fG\u000e\u00077V\u0006v\u0007\u0005\u007fHz";
      gb[66] = "B?U\u000f#{\u001e \u0006l\u0002\u001a_eY\\.jVm^\u0017\\!Ab\u001b\u0000m#\u00161Xl";
      gb[67] = "G{~nPW\u0006}s7aS\u00029}4\u001a>F+fi\\T\u000b$m-a\u0003\u0006&e-\u000eD@!jP";
      gb[68] = "=B\u000b|\u0011W`\u0013Ln|b\\\u0013\fm\u0016\u00061KNpD8fU\u000fxBU>\u0017\u0012*|\u0002 V\u001a,\u0011ZbKH\u0012FD#CN\u007f\u001e\u0006>\u0011pr\u001cD6X\u0012jF]5)\u001bw\u0018[b\u0018\fx\u0018V\\\u0012\u0017,\u0002Tm\u0010@\u007fA8";
      gb[69] = "lotp`\u007f-iy)Qw\u000fP|\u007f*g=o\u007f)knP";
      gb[70] = "\u001a(N\u0013O;\u00141\u000b\u0012,yp&Y\u0003^n\u001a|\f\u001fB\u0000\u001b(S\f\u00121\f'S\u0001,";
      gb[71] = "1\u000fRNyQ&R\tFE\u0016]\u0000\u0006@7\u00067ZS\\+hf\fVR)Yd[\u0005\u0011E";
      gb[72] = "9SR]*qxU_\u0004\u001b}\u0005\u000e\t\u0018ju:\r_Yc\u00189SR]*qxU_\u0004\u001b";
      gb[73] = "+3ymj-w,*\u000elL\"<1`i}+>y~\u0015";
      gb[74] = "\u007f2rc\\d$en6>C\u001a:)bDb`-/;U\u001a}e~9Lp+<(2>\u007ft:.;@$#&{Y";
      gb[75] = "\u000f:\u0001h\t\u001bS%R\u000b\u0018z\u0012`\r;\u0004\n\u001bh\npvA\fgOgGC[4\f\u000b";
      gb[76] = "vO\u0015>*,*PF]\rM(PZ7k p\u0012GeU";
      gb[77] = "\n\u007fs-G-V(&q&$:)-a\u001fpPd\"j[M";
      gb[78] = "k%t0!Nb'<.]2\u0006tq<,\u0002i37;#\u007f";
      gb[79] = "\u0003v\u0006q\\p\ntNo \u000fnt\u0012.G$\u000f|CyEAU}@aLpW*\u0013\" ";
      gb[80] = "T\u000b\u0017 m>\t\u0015E6\u001c<0\t\u001b:l=BT\u0005hz";
      gb[81] = "7\u001am oawBnn\u000fUL@hce5!\u0018*~7\u000b";
      gb[82] = "\u001eYQ\u001fJ\u0014__\\F{,\"Z\u0004KELK\u001b\u0002F\u001c";
      gb[83] = "6B\u000fe?%`@NdX8QAG~85;\u0017\u001e(3";
      gb[84] = "g\u0004\u0006s\u000bl:\u001aTez^\u0003\u0006\ni\noq[\u0014;\u001c";
      gb[85] = "\u0016%Ez'/\u0001x\u001er\u001bOz*\u0011tix\u0010pDhu\u0016\u0015x\u000egj-\u0019,Oc\u001b-\u001d\u007f\u0001t*/J,B\u0018";
      gb[86] = "?B0]\u007f\u0000~D=\u0004N-\u0003Ae\tpXj\u0000c\u0004)";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, q5.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(555682786756374L, 0L);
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(555682786756374L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(555682786756374L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 'T' && var8 != 228 && var8 != 165) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/q5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
