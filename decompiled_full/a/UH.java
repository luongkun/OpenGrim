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

public class UH extends xC implements F5 {
   private final AB R;
   private final AQ s;
   private final AG A;
   private final AG c;
   private final AG l;
   private final AG d;
   private final bZ X;
   private final ri n;
   private final ri D;
   private static final long a = odd.uC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[7];
   private static final String[] j = new String[7];

   public UH() {
      long var1 = a ^ 134838570354367L;
      super(eu.B(a<"o">(13671, 2415375828116308751L ^ var1), false, zO.Z));
      this.R = new AB(this).G(true);
      int[] var10004 = new int[a<"o">(20865, 3329077606660335598L ^ var1)];
      var10004[0] = a<"o">(23397, 1254847264085929246L ^ var1);
      var10004[1] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[2] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[3] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[4] = a<"o">(19285, 2912912542392548668L ^ var1);
      var10004[5] = a<"o">(5224, 8604053745290584603L ^ var1);
      this.s = new AQ(this, N9.N(var10004)).A(false);
      var10004 = new int[a<"o">(9998, 2802763681008226683L ^ var1)];
      var10004[0] = a<"o">(9068, 5131591163094504715L ^ var1);
      var10004[1] = a<"o">(1374, 964744477552292666L ^ var1);
      var10004[2] = a<"o">(1370, 2908652660671034148L ^ var1);
      var10004[3] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[4] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[5] = a<"o">(29002, 1120194243548727091L ^ var1);
      var10004[a<"o">(20865, 3329077606660335598L ^ var1)] = a<"o">(19285, 2912912542392548668L ^ var1);
      var10004[a<"o">(10735, 5307162594409062277L ^ var1)] = a<"o">(22136, 5402414520077148167L ^ var1);
      var10004[a<"o">(1691, 2485104845165867254L ^ var1)] = a<"o">(21836, 6344783946595197754L ^ var1);
      var10004[a<"o">(1565, 2836207961031585918L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(484, 5805553980601186200L ^ var1)] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[a<"o">(28016, 3942558402159139588L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(21276, 7689643692925019513L ^ var1)] = a<"o">(16264, 8724007637045905914L ^ var1);
      this.A = new AG(this, N9.N(var10004)).Y(_P.y().e().z());
      var10004 = new int[a<"o">(484, 5805553980601186200L ^ var1)];
      var10004[0] = a<"o">(23397, 1254847264085929246L ^ var1);
      var10004[1] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[2] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[3] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[4] = a<"o">(22136, 5402414520077148167L ^ var1);
      var10004[5] = a<"o">(21836, 6344783946595197754L ^ var1);
      var10004[a<"o">(20865, 3329077606660335598L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(10735, 5307162594409062277L ^ var1)] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[a<"o">(1691, 2485104845165867254L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(1565, 2836207961031585918L ^ var1)] = a<"o">(16264, 8724007637045905914L ^ var1);
      this.c = new AG(this, N9.N(var10004)).Y(_P.y().e().z().c(0.5));
      var10004 = new int[a<"o">(7624, 6084476959350238128L ^ var1)];
      var10004[0] = a<"o">(23397, 1254847264085929246L ^ var1);
      var10004[1] = a<"o">(16264, 8724007637045905914L ^ var1);
      var10004[2] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[3] = a<"o">(19285, 2912912542392548668L ^ var1);
      var10004[4] = a<"o">(29002, 1120194243548727091L ^ var1);
      var10004[5] = a<"o">(5224, 8604053745290584603L ^ var1);
      var10004[a<"o">(20865, 3329077606660335598L ^ var1)] = a<"o">(22136, 5402414520077148167L ^ var1);
      var10004[a<"o">(10735, 5307162594409062277L ^ var1)] = a<"o">(9068, 5131591163094504715L ^ var1);
      var10004[a<"o">(1691, 2485104845165867254L ^ var1)] = a<"o">(1374, 964744477552292666L ^ var1);
      var10004[a<"o">(1565, 2836207961031585918L ^ var1)] = a<"o">(1370, 2908652660671034148L ^ var1);
      var10004[a<"o">(484, 5805553980601186200L ^ var1)] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[a<"o">(28016, 3942558402159139588L ^ var1)] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[a<"o">(21276, 7689643692925019513L ^ var1)] = a<"o">(29002, 1120194243548727091L ^ var1);
      var10004[a<"o">(9998, 2802763681008226683L ^ var1)] = a<"o">(19285, 2912912542392548668L ^ var1);
      var10004[a<"o">(31341, 4405037635291040781L ^ var1)] = a<"o">(22136, 5402414520077148167L ^ var1);
      var10004[a<"o">(27751, 7847838235415534081L ^ var1)] = a<"o">(21836, 6344783946595197754L ^ var1);
      var10004[a<"o">(1173, 6672806070131241723L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(7001, 227985133715467556L ^ var1)] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[a<"o">(16682, 7740594631774631773L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(24671, 7673938806447330863L ^ var1)] = a<"o">(16264, 8724007637045905914L ^ var1);
      this.l = new AG(this, N9.N(var10004)).w(Kf.I);
      var10004 = new int[a<"o">(7001, 227985133715467556L ^ var1)];
      var10004[0] = a<"o">(23397, 1254847264085929246L ^ var1);
      var10004[1] = a<"o">(16264, 8724007637045905914L ^ var1);
      var10004[2] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[3] = a<"o">(19285, 2912912542392548668L ^ var1);
      var10004[4] = a<"o">(29002, 1120194243548727091L ^ var1);
      var10004[5] = a<"o">(5224, 8604053745290584603L ^ var1);
      var10004[a<"o">(20865, 3329077606660335598L ^ var1)] = a<"o">(22136, 5402414520077148167L ^ var1);
      var10004[a<"o">(10735, 5307162594409062277L ^ var1)] = a<"o">(23397, 1254847264085929246L ^ var1);
      var10004[a<"o">(1691, 2485104845165867254L ^ var1)] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[a<"o">(1565, 2836207961031585918L ^ var1)] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[a<"o">(484, 5805553980601186200L ^ var1)] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[a<"o">(28016, 3942558402159139588L ^ var1)] = a<"o">(22136, 5402414520077148167L ^ var1);
      var10004[a<"o">(21276, 7689643692925019513L ^ var1)] = a<"o">(21836, 6344783946595197754L ^ var1);
      var10004[a<"o">(9998, 2802763681008226683L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(31341, 4405037635291040781L ^ var1)] = a<"o">(7851, 2205724934477129930L ^ var1);
      var10004[a<"o">(27751, 7847838235415534081L ^ var1)] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[a<"o">(1173, 6672806070131241723L ^ var1)] = a<"o">(16264, 8724007637045905914L ^ var1);
      this.d = new AG(this, N9.N(var10004)).w(Kf.I.k(0.5));
      this.X = new bZ(
         this,
         N9.N(
            new int[]{
               a<"o">(10041, 9176634861967479107L ^ var1),
               a<"o">(25070, 4532494304790861701L ^ var1),
               a<"o">(5224, 8604053745290584603L ^ var1),
               a<"o">(19285, 2912912542392548668L ^ var1)
            }
         )
      );
      this.n = new ri(
         this.X,
         N9.N(
            new int[]{
               a<"o">(10041, 9176634861967479107L ^ var1),
               a<"o">(25070, 4532494304790861701L ^ var1),
               a<"o">(5224, 8604053745290584603L ^ var1),
               a<"o">(19285, 2912912542392548668L ^ var1),
               a<"o">(7851, 2205724934477129930L ^ var1)
            }
         )
      );
      bZ var10003 = this.X;
      var10004 = new int[a<"o">(20865, 3329077606660335598L ^ var1)];
      var10004[0] = a<"o">(24476, 72069578677217773L ^ var1);
      var10004[1] = a<"o">(10500, 6002212481134960486L ^ var1);
      var10004[2] = a<"o">(1370, 2908652660671034148L ^ var1);
      var10004[3] = a<"o">(23958, 8632817895812426746L ^ var1);
      var10004[4] = a<"o">(25070, 4532494304790861701L ^ var1);
      var10004[5] = a<"o">(22008, 9218680883710944184L ^ var1);
      this.D = new ri(var10003, N9.N(var10004)).a();
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UH.a J
      // 003: ldc2_w 77547358209787
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -5051422134331232787
      // 00c: lload 4
      // 00e: invokedynamic ¥ (JJ)[La/AY; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: invokevirtual a/UH.k ()Z
      // 019: ifne 028
      // 01c: return
      // 01d: ldc2_w -5051555384680818993
      // 020: lload 4
      // 022: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: athrow
      // 028: aload 3
      // 029: invokevirtual a/Dw.U ()La/C0D;
      // 02c: astore 7
      // 02e: aload 7
      // 030: getstatic a/a2.s La/CPq;
      // 033: aload 0
      // 034: getfield a/UH.A La/AG;
      // 037: invokevirtual a/AG.C ()La/pD;
      // 03a: bipush 1
      // 03b: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 03e: getstatic a/i3.Z La/i3;
      // 041: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 044: astore 8
      // 046: aload 7
      // 048: getstatic a/a2.s La/CPq;
      // 04b: aload 0
      // 04c: getfield a/UH.l La/AG;
      // 04f: invokevirtual a/AG.C ()La/pD;
      // 052: bipush 1
      // 053: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 056: getstatic a/i3.Z La/i3;
      // 059: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 05c: astore 9
      // 05e: aload 7
      // 060: getstatic a/a2.j La/CPq;
      // 063: aload 0
      // 064: getfield a/UH.c La/AG;
      // 067: invokevirtual a/AG.C ()La/pD;
      // 06a: bipush 1
      // 06b: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 06e: getstatic a/i3.Z La/i3;
      // 071: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 074: astore 10
      // 076: aload 7
      // 078: getstatic a/a2.j La/CPq;
      // 07b: aload 0
      // 07c: getfield a/UH.d La/AG;
      // 07f: invokevirtual a/AG.C ()La/pD;
      // 082: bipush 1
      // 083: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 086: getstatic a/i3.Z La/i3;
      // 089: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 08c: astore 11
      // 08e: invokestatic a/_P.w ()La/gt;
      // 091: ldc_w a/hq
      // 094: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 097: checkcast a/hq
      // 09a: astore 12
      // 09c: aload 2
      // 09d: invokevirtual a/J.X ()Ljava/util/List;
      // 0a0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0a5: astore 13
      // 0a7: aload 13
      // 0a9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ae: ifeq 1c6
      // 0b1: aload 13
      // 0b3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b8: checkcast a/O3
      // 0bb: astore 14
      // 0bd: aload 0
      // 0be: getfield a/UH.R La/AB;
      // 0c1: aload 14
      // 0c3: invokevirtual a/AB.f (La/O3;)Z
      // 0c6: ifne 0dc
      // 0c9: aload 6
      // 0cb: ifnonnull 0a7
      // 0ce: goto 0dc
      // 0d1: ldc2_w -5051555384680818993
      // 0d4: lload 4
      // 0d6: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 14
      // 0de: invokevirtual a/O3.f ()La/W5;
      // 0e1: astore 15
      // 0e3: aload 0
      // 0e4: getfield a/UH.D La/ri;
      // 0e7: invokevirtual a/ri.P ()Z
      // 0ea: aload 6
      // 0ec: ifnull 126
      // 0ef: ifeq 13f
      // 0f2: goto 100
      // 0f5: ldc2_w -5051555384680818993
      // 0f8: lload 4
      // 0fa: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 12
      // 102: aload 6
      // 104: ifnull 12b
      // 107: goto 115
      // 10a: ldc2_w -5051555384680818993
      // 10d: lload 4
      // 10f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: invokevirtual a/hq.L ()Z
      // 118: goto 126
      // 11b: ldc2_w -5051555384680818993
      // 11e: lload 4
      // 120: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: ifeq 13f
      // 129: aload 12
      // 12b: aload 14
      // 12d: invokevirtual a/O3.S ()La/SI;
      // 130: invokevirtual a/hq.d (La/SI;)F
      // 133: fstore 16
      // 135: aload 15
      // 137: fload 16
      // 139: f2d
      // 13a: invokevirtual a/W5.Y (D)La/W5;
      // 13d: astore 15
      // 13f: aload 15
      // 141: invokestatic a/a2.e (La/W5;)La/Cut;
      // 144: astore 16
      // 146: aload 14
      // 148: invokevirtual a/O3.d ()Z
      // 14b: ifeq 15e
      // 14e: aload 9
      // 150: goto 160
      // 153: ldc2_w -5051555384680818993
      // 156: lload 4
      // 158: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 8
      // 160: aload 16
      // 162: getstatic a/od.T La/od;
      // 165: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 168: aload 0
      // 169: getfield a/UH.s La/AQ;
      // 16c: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 16f: checkcast java/lang/Boolean
      // 172: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 175: aload 6
      // 177: ifnull 19e
      // 17a: ifeq 1c1
      // 17d: goto 18b
      // 180: ldc2_w -5051555384680818993
      // 183: lload 4
      // 185: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: aload 14
      // 18d: invokevirtual a/O3.d ()Z
      // 190: goto 19e
      // 193: ldc2_w -5051555384680818993
      // 196: lload 4
      // 198: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: ifeq 1b1
      // 1a1: aload 11
      // 1a3: goto 1b3
      // 1a6: ldc2_w -5051555384680818993
      // 1a9: lload 4
      // 1ab: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: aload 10
      // 1b3: aload 16
      // 1b5: getstatic a/od.T La/od;
      // 1b8: ldc2_w 0.5
      // 1bb: invokevirtual a/od.k (D)La/od;
      // 1be: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 1c1: aload 6
      // 1c3: ifnonnull 0a7
      // 1c6: return
      // try (8 -> 12): 12 a/Pl
      // try (75 -> 82): 83 a/Pl
      // try (90 -> 96): 97 a/Pl
      // try (95 -> 104): 105 a/Pl
      // try (101 -> 110): 111 a/Pl
      // try (129 -> 134): 134 a/Pl
      // try (139 -> 150): 151 a/Pl
      // try (149 -> 157): 158 a/Pl
      // try (162 -> 165): 165 a/Pl
   }

   static {
      a();
      long var0 = a ^ 44382249107068L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[33];
      int var5 = 0;
      String var6 = "©).á\u0096©hG¥N\u0085M\u009eÍçGyXbb\u0096J+ÐÂE\u0098Ë ³Ë\u0091º\u008aÈ^ì@?\u0083\t#Q¿¡\u0005eØä¹óRô$\u000f¸Æ*è§\u001aèlë\u0097à.ê\u009ed\u0017\u00864úG0Æ5N\u0015º}¹\u0099Ûè;ª\u000b/Cñ\u0004¦\u001bÁ+Uú¨Ê\\-dC\u0015\u0001\u0011ÖØv\u00944>©\u0093\\\u0016\u008f\u0084I!\u0013ã\u0003°\u0006¨qFL\u0086`E\u009f\u008cÄ8\f\u001f]$¯\u0080§©Ý\byßNÚMNY¢ÜI©¿(^YõG\u0082ðã\u0001\u001f\r\u0087\u0017þ\u0016\u0097év\u008a8\u0005Å\u0003C\u001aMï4C(\u0094\u0094Ûý1\u007fç\u001aÐB\u008exwÇ\u0082 ÝÏ4.Ü\u0085RaÿÀ\u0088ç\u0092\u008d\u0096é\f(\u0012\u009a\u001c+æÌ\u0013:\u0092D$\u009b\u0014\u001eò\u008c\n69*4æ\u009b\u008e";
      int var7 = "©).á\u0096©hG¥N\u0085M\u009eÍçGyXbb\u0096J+ÐÂE\u0098Ë ³Ë\u0091º\u008aÈ^ì@?\u0083\t#Q¿¡\u0005eØä¹óRô$\u000f¸Æ*è§\u001aèlë\u0097à.ê\u009ed\u0017\u00864úG0Æ5N\u0015º}¹\u0099Ûè;ª\u000b/Cñ\u0004¦\u001bÁ+Uú¨Ê\\-dC\u0015\u0001\u0011ÖØv\u00944>©\u0093\\\u0016\u008f\u0084I!\u0013ã\u0003°\u0006¨qFL\u0086`E\u009f\u008cÄ8\f\u001f]$¯\u0080§©Ý\byßNÚMNY¢ÜI©¿(^YõG\u0082ðã\u0001\u001f\r\u0087\u0017þ\u0016\u0097év\u008a8\u0005Å\u0003C\u001aMï4C(\u0094\u0094Ûý1\u007fç\u001aÐB\u008exwÇ\u0082 ÝÏ4.Ü\u0085RaÿÀ\u0088ç\u0092\u008d\u0096é\f(\u0012\u009a\u001c+æÌ\u0013:\u0092D$\u009b\u0014\u001eò\u008c\n69*4æ\u009b\u008e"
         .length();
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
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Ö\\½ê'w¯\u0092\u009c\u0002ð\u0010´æì_";
                  var7 = "Ö\\½ê'w¯\u0092\u009c\u0002ð\u0010´æì_".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20416;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UH", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/UH" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 40;
         case 1 -> 53;
         case 2 -> 13;
         case 3 -> 56;
         case 4 -> 4;
         case 5 -> 22;
         case 6 -> 41;
         case 7 -> 47;
         case 8 -> 29;
         case 9 -> 44;
         case 10 -> 27;
         case 11 -> 32;
         case 12 -> 6;
         case 13 -> 0;
         case 14 -> 45;
         case 15 -> 52;
         case 16 -> 31;
         case 17 -> 1;
         case 18 -> 61;
         case 19 -> 63;
         case 20 -> 55;
         case 21 -> 33;
         case 22 -> 19;
         case 23 -> 50;
         case 24 -> 17;
         case 25 -> 5;
         case 26 -> 36;
         case 27 -> 49;
         case 28 -> 38;
         case 29 -> 58;
         case 30 -> 42;
         case 31 -> 11;
         case 32 -> 2;
         case 33 -> 25;
         case 34 -> 46;
         case 35 -> 30;
         case 36 -> 3;
         case 37 -> 21;
         case 38 -> 8;
         case 39 -> 57;
         case 40 -> 59;
         case 41 -> 15;
         case 42 -> 60;
         case 43 -> 23;
         case 44 -> 62;
         case 45 -> 9;
         case 46 -> 14;
         case 47 -> 34;
         case 48 -> 24;
         case 49 -> 37;
         case 50 -> 16;
         case 51 -> 43;
         case 52 -> 39;
         case 53 -> 35;
         case 54 -> 12;
         case 55 -> 28;
         case 56 -> 48;
         case 57 -> 54;
         case 58 -> 10;
         case 59 -> 18;
         case 60 -> 26;
         case 61 -> 20;
         case 62 -> 51;
         default -> 7;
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
      h[0] = "8\u0016'\u001b";
      h[1] = "(K\u0018\u001a";
      h[2] = "f4Q\u0011";
      h[3] = "ba\u001b\u001dv\u000f\u0002";
      h[4] = "M\u001b\u00184\u0007=F\u0014\t{f3M\u001f\r!";
      h[5] = "\u00020V\u001f\bnY1Q/[\u000fCbU\u001eUvS P/L1^mQV\\s[\\";
      h[6] = "\u0005\u0004M)S`X\u0005\u001b7-E<[\u0016$A?C\u001c\u001a%F\u000e";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, UH.class.getClassLoader());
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
            var12 = b(297946793078921L, 0L);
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
            var23 = b(297946793078921L, 0L);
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
            var23 = b(297946793078921L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 216 && var8 != 'f' && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/UH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
