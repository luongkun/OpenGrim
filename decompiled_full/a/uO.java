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

public class uO extends xC implements F5 {
   private final bN A;
   private final AQ I;
   private final bZ f;
   private final ri k;
   private final ri g;
   private final AG z;
   private final bN V;
   private final AQ M;
   private final bE o;
   private final List<CEs> D;
   private final List<dH> J;
   private final Map<UUID, jo> n;
   private final Pw<Ld> U;
   private final aZ r;
   private static final long a = odd.NB(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] h;
   private static final ConcurrentMap j;
   private static final Map l;
   private static final Object[] p = new Object[7];
   private static final String[] q = new String[7];

   public uO() {
      long var1 = a ^ 69490403481444L;
      super(eu.B(b<"i">(27313, 3730410941919146262L ^ var1), false, zO.Z));
      int[] var10004 = new int[b<"i">(6211, 7212727510616851397L ^ var1)];
      var10004[0] = b<"i">(16811, 8808326593444026924L ^ var1);
      var10004[1] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[2] = b<"i">(28492, 412370171259991241L ^ var1);
      var10004[3] = b<"i">(30432, 2956355236815088990L ^ var1);
      var10004[4] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[5] = b<"i">(10367, 1862261423410410480L ^ var1);
      var10004[b<"i">(31774, 5615193094064252863L ^ var1)] = b<"i">(5607, 6106740970002697831L ^ var1);
      var10004[b<"i">(11652, 3760957921757787702L ^ var1)] = b<"i">(9809, 4058939326180195809L ^ var1);
      var10004[b<"i">(24768, 6685151437492173666L ^ var1)] = b<"i">(19638, 5863731305310721819L ^ var1);
      var10004[b<"i">(27882, 4087213371917514603L ^ var1)] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[b<"i">(9190, 7167604640870103160L ^ var1)] = b<"i">(29510, 3624127308738963662L ^ var1);
      var10004[b<"i">(714, 3585853201473526088L ^ var1)] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[b<"i">(10490, 7735469330688996173L ^ var1)] = b<"i">(30432, 2956355236815088990L ^ var1);
      this.A = new bN(this, N9.N(var10004)).N(1.0).j(0.0).B(100.0).F(5.0).P(a<"c">(5872, 6305655325749729652L ^ var1));
      var10004 = new int[b<"i">(20138, 3140059406143001873L ^ var1)];
      var10004[0] = b<"i">(29840, 7195378770634518314L ^ var1);
      var10004[1] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[2] = b<"i">(30171, 991757848659897975L ^ var1);
      var10004[3] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[4] = b<"i">(24589, 8000355046307969934L ^ var1);
      var10004[5] = b<"i">(9809, 4058939326180195809L ^ var1);
      var10004[b<"i">(31774, 5615193094064252863L ^ var1)] = b<"i">(12745, 579174608883935866L ^ var1);
      var10004[b<"i">(11652, 3760957921757787702L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(24768, 6685151437492173666L ^ var1)] = b<"i">(30477, 1522494250723749051L ^ var1);
      var10004[b<"i">(27882, 4087213371917514603L ^ var1)] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[b<"i">(9190, 7167604640870103160L ^ var1)] = b<"i">(28492, 412370171259991241L ^ var1);
      var10004[b<"i">(714, 3585853201473526088L ^ var1)] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[b<"i">(10490, 7735469330688996173L ^ var1)] = b<"i">(27313, 3730410941919146262L ^ var1);
      var10004[b<"i">(6211, 7212727510616851397L ^ var1)] = b<"i">(17744, 1897754450434694906L ^ var1);
      var10004[b<"i">(6243, 2779468139540628476L ^ var1)] = b<"i">(30477, 1522494250723749051L ^ var1);
      var10004[b<"i">(10460, 2341340839802270563L ^ var1)] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[b<"i">(7606, 4424514233191056925L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(17419, 5159446286132453249L ^ var1)] = b<"i">(24589, 8000355046307969934L ^ var1);
      this.I = new AQ(this, N9.N(var10004)).A(false);
      var10004 = new int[b<"i">(8138, 7476345521180656750L ^ var1)];
      var10004[0] = b<"i">(24348, 7866934431575114920L ^ var1);
      var10004[1] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[2] = b<"i">(10367, 1862261423410410480L ^ var1);
      var10004[3] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[4] = b<"i">(30477, 1522494250723749051L ^ var1);
      var10004[5] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[b<"i">(31774, 5615193094064252863L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(11652, 3760957921757787702L ^ var1)] = b<"i">(24589, 8000355046307969934L ^ var1);
      var10004[b<"i">(24768, 6685151437492173666L ^ var1)] = b<"i">(9809, 4058939326180195809L ^ var1);
      var10004[b<"i">(27882, 4087213371917514603L ^ var1)] = b<"i">(16811, 8808326593444026924L ^ var1);
      var10004[b<"i">(9190, 7167604640870103160L ^ var1)] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[b<"i">(714, 3585853201473526088L ^ var1)] = b<"i">(24589, 8000355046307969934L ^ var1);
      var10004[b<"i">(10490, 7735469330688996173L ^ var1)] = b<"i">(30984, 1299282461172245166L ^ var1);
      var10004[b<"i">(6211, 7212727510616851397L ^ var1)] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[b<"i">(6243, 2779468139540628476L ^ var1)] = b<"i">(30432, 2956355236815088990L ^ var1);
      var10004[b<"i">(10460, 2341340839802270563L ^ var1)] = b<"i">(9809, 4058939326180195809L ^ var1);
      var10004[b<"i">(7606, 4424514233191056925L ^ var1)] = b<"i">(374, 7362181600652057310L ^ var1);
      var10004[b<"i">(17419, 5159446286132453249L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(20138, 3140059406143001873L ^ var1)] = b<"i">(30984, 1299282461172245166L ^ var1);
      var10004[b<"i">(14338, 7163961576686674871L ^ var1)] = b<"i">(20955, 3789741672869562979L ^ var1);
      this.f = new bZ(this, N9.N(var10004));
      bZ var10003 = this.f;
      var10004 = new int[b<"i">(31774, 5615193094064252863L ^ var1)];
      var10004[0] = b<"i">(1381, 2795288313895509736L ^ var1);
      var10004[1] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[2] = b<"i">(29510, 3624127308738963662L ^ var1);
      var10004[3] = b<"i">(25074, 5755264552102869597L ^ var1);
      var10004[4] = b<"i">(26016, 3883855619707158041L ^ var1);
      var10004[5] = b<"i">(20955, 3789741672869562979L ^ var1);
      this.k = new ri(var10003, N9.N(var10004));
      var10003 = this.f;
      var10004 = new int[b<"i">(24768, 6685151437492173666L ^ var1)];
      var10004[0] = b<"i">(19638, 5863731305310721819L ^ var1);
      var10004[1] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[2] = b<"i">(11187, 5271938135280676879L ^ var1);
      var10004[3] = b<"i">(30477, 1522494250723749051L ^ var1);
      var10004[4] = b<"i">(23770, 4643983445797013342L ^ var1);
      var10004[5] = b<"i">(30432, 2956355236815088990L ^ var1);
      var10004[b<"i">(31774, 5615193094064252863L ^ var1)] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[b<"i">(11652, 3760957921757787702L ^ var1)] = b<"i">(30984, 1299282461172245166L ^ var1);
      this.g = new ri(var10003, N9.N(var10004));
      var10004 = new int[b<"i">(6243, 2779468139540628476L ^ var1)];
      var10004[0] = b<"i">(24348, 7866934431575114920L ^ var1);
      var10004[1] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[2] = b<"i">(10367, 1862261423410410480L ^ var1);
      var10004[3] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[4] = b<"i">(30477, 1522494250723749051L ^ var1);
      var10004[5] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[b<"i">(31774, 5615193094064252863L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(11652, 3760957921757787702L ^ var1)] = b<"i">(24589, 8000355046307969934L ^ var1);
      var10004[b<"i">(24768, 6685151437492173666L ^ var1)] = b<"i">(9809, 4058939326180195809L ^ var1);
      var10004[b<"i">(27882, 4087213371917514603L ^ var1)] = b<"i">(5641, 8779643358912499114L ^ var1);
      var10004[b<"i">(9190, 7167604640870103160L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(714, 3585853201473526088L ^ var1)] = b<"i">(26016, 3883855619707158041L ^ var1);
      var10004[b<"i">(10490, 7735469330688996173L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(6211, 7212727510616851397L ^ var1)] = b<"i">(30432, 2956355236815088990L ^ var1);
      this.z = new AG(this, N9.N(var10004)).<AG>w(od.T).<AG>F(false).m(false);
      var10004 = new int[b<"i">(31774, 5615193094064252863L ^ var1)];
      var10004[0] = b<"i">(2115, 2929862350718456781L ^ var1);
      var10004[1] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[2] = b<"i">(16757, 380501852806847189L ^ var1);
      var10004[3] = b<"i">(30171, 991757848659897975L ^ var1);
      var10004[4] = b<"i">(5607, 6106740970002697831L ^ var1);
      var10004[5] = b<"i">(30477, 1522494250723749051L ^ var1);
      this.V = new bN(this, N9.N(var10004)).N(0.1).j(0.1).B(3.0).F(2.8).P(a<"c">(14158, 55339052502317259L ^ var1));
      this.M = new AQ(
            this,
            N9.N(
               new int[]{
                  b<"i">(29840, 7195378770634518314L ^ var1),
                  b<"i">(17744, 1897754450434694906L ^ var1),
                  b<"i">(19068, 1529170809486971341L ^ var1),
                  b<"i">(20955, 3789741672869562979L ^ var1),
                  b<"i">(26016, 3883855619707158041L ^ var1)
               }
            )
         )
         .A(true);
      var10004 = new int[b<"i">(714, 3585853201473526088L ^ var1)];
      var10004[0] = b<"i">(5641, 8779643358912499114L ^ var1);
      var10004[1] = b<"i">(26016, 3883855619707158041L ^ var1);
      var10004[2] = b<"i">(20955, 3789741672869562979L ^ var1);
      var10004[3] = b<"i">(17744, 1897754450434694906L ^ var1);
      var10004[4] = b<"i">(30432, 2956355236815088990L ^ var1);
      var10004[5] = b<"i">(9809, 4058939326180195809L ^ var1);
      var10004[b<"i">(31774, 5615193094064252863L ^ var1)] = b<"i">(1381, 2795288313895509736L ^ var1);
      var10004[b<"i">(11652, 3760957921757787702L ^ var1)] = b<"i">(25074, 5755264552102869597L ^ var1);
      var10004[b<"i">(24768, 6685151437492173666L ^ var1)] = b<"i">(1723, 7687373876844322103L ^ var1);
      var10004[b<"i">(27882, 4087213371917514603L ^ var1)] = b<"i">(30477, 1522494250723749051L ^ var1);
      var10004[b<"i">(9190, 7167604640870103160L ^ var1)] = b<"i">(10367, 1862261423410410480L ^ var1);
      this.o = new bE(this, N9.N(var10004)).i(fS.NONE);
      this.D = new ArrayList<>();
      this.J = new ArrayList<>();
      this.n = new LinkedHashMap<>();
      this.U = Pw.L();
      this.r = aZ.I();
      this.V.P(this.M::f);
   }

   @Override
   public void R() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uO.a J
      // 03: ldc2_w 96927388735131
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 115021881891366
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 3077638369436498071
      // 13: lload 1
      // 14: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: invokespecial a/xC.R ()V
      // 1d: aload 0
      // 1e: lload 3
      // 1f: bipush 1
      // 20: anewarray 364
      // 23: dup_x2
      // 24: dup_x2
      // 25: pop
      // 26: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29: bipush 0
      // 2a: swap
      // 2b: aastore
      // 2c: invokevirtual a/uO.E ([Ljava/lang/Object;)V
      // 2f: astore 5
      // 31: aload 0
      // 32: getfield a/uO.J Ljava/util/List;
      // 35: invokeinterface java/util/List.clear ()V 1
      // 3a: aload 5
      // 3c: invokestatic a/ia.N ()La/ia;
      // 3f: invokeinterface a/ia.q ()La/aa; 1
      // 44: astore 6
      // 46: ifnonnull 87
      // 49: aload 6
      // 4b: invokeinterface a/aa.P ()Z 1
      // 50: ifeq 7e
      // 53: goto 60
      // 56: ldc2_w 3077427619466837699
      // 59: lload 1
      // 5a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: getfield a/uO.J Ljava/util/List;
      // 64: aload 6
      // 66: invokeinterface a/aa.P ()Ljava/util/Collection; 1
      // 6b: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 70: pop
      // 71: goto 7e
      // 74: ldc2_w 3077427619466837699
      // 77: lload 1
      // 78: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 0
      // 7f: getfield a/uO.n Ljava/util/Map;
      // 82: invokeinterface java/util/Map.clear ()V 1
      // 87: return
      // try (35 -> 39): 40 a/Pl
      // try (36 -> 50): 51 a/Pl
   }

   @Override
   public void W() {
      super.W();
      this.U.A();
   }

   @EventHandler
   public void h(Yr var1) {
      this.n.clear();
      this.D.clear();
      this.J.clear();
   }

   @EventHandler
   public void q(JC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/uO.a J
      // 003: ldc2_w 39221096392733
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7767710699869420015
      // 00b: lload 2
      // 00c: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: getfield a/uO.n Ljava/util/Map;
      // 017: invokeinterface java/util/Map.isEmpty ()Z 1
      // 01c: ifeq 02a
      // 01f: return
      // 020: ldc2_w -7767790642144722875
      // 023: lload 2
      // 024: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: aload 1
      // 02b: invokevirtual a/JC.x ()La/SI;
      // 02e: astore 6
      // 030: aload 6
      // 032: aload 4
      // 034: ifnonnull 059
      // 037: instanceof a/CEs
      // 03a: ifeq 275
      // 03d: goto 04a
      // 040: ldc2_w -7767790642144722875
      // 043: lload 2
      // 044: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 6
      // 04c: goto 059
      // 04f: ldc2_w -7767790642144722875
      // 052: lload 2
      // 053: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: checkcast a/CEs
      // 05c: astore 5
      // 05e: invokestatic a/_P.n ()La/x_;
      // 061: aload 4
      // 063: ifnonnull 0a8
      // 066: aload 5
      // 068: invokevirtual a/x_.c (La/CEs;)Z
      // 06b: ifeq 086
      // 06e: goto 07b
      // 071: ldc2_w -7767790642144722875
      // 074: lload 2
      // 075: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: return
      // 07c: ldc2_w -7767790642144722875
      // 07f: lload 2
      // 080: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: aload 4
      // 089: ifnonnull 0bf
      // 08c: getfield a/uO.n Ljava/util/Map;
      // 08f: aload 5
      // 091: invokeinterface a/CEs.i ()Ljava/util/UUID; 1
      // 096: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 09b: goto 0a8
      // 09e: ldc2_w -7767790642144722875
      // 0a1: lload 2
      // 0a2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: ifnull 275
      // 0ab: aload 0
      // 0ac: getfield a/uO.I La/AQ;
      // 0af: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 0b2: goto 0bf
      // 0b5: ldc2_w -7767790642144722875
      // 0b8: lload 2
      // 0b9: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: checkcast java/lang/Boolean
      // 0c2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c5: ifeq 275
      // 0c8: aload 5
      // 0ca: invokeinterface a/CEs.K ()La/RR; 1
      // 0cf: invokevirtual a/RR.u ()Ljava/lang/String;
      // 0d2: astore 6
      // 0d4: bipush 3
      // 0d5: anewarray 464
      // 0d8: dup
      // 0d9: bipush 0
      // 0da: sipush 11652
      // 0dd: ldc2_w 3760936512943049039
      // 0e0: lload 2
      // 0e1: lxor
      // 0e2: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: newarray 10
      // 0e9: dup
      // 0ea: bipush 0
      // 0eb: sipush 24348
      // 0ee: ldc2_w 7866921824213744593
      // 0f1: lload 2
      // 0f2: lxor
      // 0f3: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: iastore
      // 0f9: dup
      // 0fa: bipush 1
      // 0fb: sipush 26016
      // 0fe: ldc2_w 3883834074528776544
      // 101: lload 2
      // 102: lxor
      // 103: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: iastore
      // 109: dup
      // 10a: bipush 2
      // 10b: sipush 17744
      // 10e: ldc2_w 1897758197243421059
      // 111: lload 2
      // 112: lxor
      // 113: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: iastore
      // 119: dup
      // 11a: bipush 3
      // 11b: sipush 31777
      // 11e: ldc2_w 1806418210844874981
      // 121: lload 2
      // 122: lxor
      // 123: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: iastore
      // 129: dup
      // 12a: bipush 4
      // 12b: sipush 20955
      // 12e: ldc2_w 3789710231004951834
      // 131: lload 2
      // 132: lxor
      // 133: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: iastore
      // 139: dup
      // 13a: bipush 5
      // 13b: sipush 30432
      // 13e: ldc2_w 2956342624126931495
      // 141: lload 2
      // 142: lxor
      // 143: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: iastore
      // 149: dup
      // 14a: sipush 31774
      // 14d: ldc2_w 5615197941485082822
      // 150: lload 2
      // 151: lxor
      // 152: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: sipush 9809
      // 15a: ldc2_w 4058908022825632408
      // 15d: lload 2
      // 15e: lxor
      // 15f: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: iastore
      // 165: aastore
      // 166: dup
      // 167: bipush 1
      // 168: aload 6
      // 16a: invokestatic a/cb.q (Ljava/lang/String;)[I
      // 16d: aastore
      // 16e: dup
      // 16f: bipush 2
      // 170: sipush 714
      // 173: ldc2_w 3585884431813109297
      // 176: lload 2
      // 177: lxor
      // 178: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: newarray 10
      // 17f: dup
      // 180: bipush 0
      // 181: sipush 9809
      // 184: ldc2_w 4058908022825632408
      // 187: lload 2
      // 188: lxor
      // 189: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: iastore
      // 18f: dup
      // 190: bipush 1
      // 191: sipush 26016
      // 194: ldc2_w 3883834074528776544
      // 197: lload 2
      // 198: lxor
      // 199: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: iastore
      // 19f: dup
      // 1a0: bipush 2
      // 1a1: sipush 1723
      // 1a4: ldc2_w 7687386553990537806
      // 1a7: lload 2
      // 1a8: lxor
      // 1a9: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: iastore
      // 1af: dup
      // 1b0: bipush 3
      // 1b1: sipush 30171
      // 1b4: ldc2_w 991761802733818126
      // 1b7: lload 2
      // 1b8: lxor
      // 1b9: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: iastore
      // 1bf: dup
      // 1c0: bipush 4
      // 1c1: sipush 30171
      // 1c4: ldc2_w 991761802733818126
      // 1c7: lload 2
      // 1c8: lxor
      // 1c9: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: iastore
      // 1cf: dup
      // 1d0: bipush 5
      // 1d1: sipush 20955
      // 1d4: ldc2_w 3789710231004951834
      // 1d7: lload 2
      // 1d8: lxor
      // 1d9: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: iastore
      // 1df: dup
      // 1e0: sipush 31774
      // 1e3: ldc2_w 5615197941485082822
      // 1e6: lload 2
      // 1e7: lxor
      // 1e8: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: sipush 30984
      // 1f0: ldc2_w 1299260021565365719
      // 1f3: lload 2
      // 1f4: lxor
      // 1f5: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: iastore
      // 1fb: dup
      // 1fc: sipush 11652
      // 1ff: ldc2_w 3760936512943049039
      // 202: lload 2
      // 203: lxor
      // 204: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: sipush 9809
      // 20c: ldc2_w 4058908022825632408
      // 20f: lload 2
      // 210: lxor
      // 211: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: iastore
      // 217: dup
      // 218: sipush 24768
      // 21b: ldc2_w 6685155254087812123
      // 21e: lload 2
      // 21f: lxor
      // 220: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: sipush 16757
      // 228: ldc2_w 380498041573615020
      // 22b: lload 2
      // 22c: lxor
      // 22d: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: iastore
      // 233: dup
      // 234: sipush 27882
      // 237: ldc2_w 4087208460096800786
      // 23a: lload 2
      // 23b: lxor
      // 23c: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: sipush 24589
      // 244: ldc2_w 8000332606734632183
      // 247: lload 2
      // 248: lxor
      // 249: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: iastore
      // 24f: dup
      // 250: sipush 9190
      // 253: ldc2_w 7167600755524028161
      // 256: lload 2
      // 257: lxor
      // 258: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: sipush 32199
      // 260: ldc2_w 3837621136436893979
      // 263: lload 2
      // 264: lxor
      // 265: invokedynamic i (IJ)I bsm=a/uO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: iastore
      // 26b: aastore
      // 26c: invokestatic a/cb.S ([[I)[I
      // 26f: invokestatic a/N9.N ([I)La/N9;
      // 272: invokestatic a/sm.V (La/N9;)V
      // 275: return
      // try (8 -> 13): 13 a/Pl
      // try (20 -> 25): 26 a/Pl
      // try (23 -> 31): 32 a/Pl
      // try (38 -> 44): 45 a/Pl
      // try (41 -> 50): 50 a/Pl
      // try (54 -> 61): 62 a/Pl
      // try (66 -> 70): 71 a/Pl
   }

   @EventHandler
   public void p(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/uO.a J
      // 003: ldc2_w 83219870005597
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 1089335337469
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 32
      // 018: lshl
      // 019: bipush 32
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: pop2
      // 020: dup2
      // 021: ldc2_w 20933213975862
      // 024: lxor
      // 025: lstore 6
      // 027: dup2
      // 028: ldc2_w 78656070132570
      // 02b: lxor
      // 02c: lstore 8
      // 02e: dup2
      // 02f: ldc2_w 135287547131360
      // 032: lxor
      // 033: lstore 10
      // 035: pop2
      // 036: ldc2_w 392908684705322833
      // 039: lload 2
      // 03a: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 12
      // 041: aload 0
      // 042: aload 12
      // 044: ifnonnull 080
      // 047: invokevirtual a/uO.k ()Z
      // 04a: ifne 06c
      // 04d: goto 05a
      // 050: ldc2_w 392705468378829061
      // 053: lload 2
      // 054: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: getfield a/uO.U La/Pw;
      // 05e: invokevirtual a/Pw.A ()V
      // 061: return
      // 062: ldc2_w 392705468378829061
      // 065: lload 2
      // 066: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: lload 6
      // 06f: bipush 1
      // 070: anewarray 364
      // 073: dup_x2
      // 074: dup_x2
      // 075: pop
      // 076: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 079: bipush 0
      // 07a: swap
      // 07b: aastore
      // 07c: invokevirtual a/uO.c ([Ljava/lang/Object;)V
      // 07f: aload 0
      // 080: getfield a/uO.A La/bN;
      // 083: invokevirtual a/bN.c ()I
      // 086: i2f
      // 087: invokestatic a/aD.T ()F
      // 08a: fmul
      // 08b: invokestatic java/lang/Math.round (F)I
      // 08e: istore 13
      // 090: invokestatic a/ia.N ()La/ia;
      // 093: invokeinterface a/ia.q ()La/aa; 1
      // 098: astore 14
      // 09a: aload 14
      // 09c: invokeinterface a/aa.P ()Z 1
      // 0a1: aload 12
      // 0a3: ifnonnull 0cd
      // 0a6: ifeq 0d0
      // 0a9: goto 0b6
      // 0ac: ldc2_w 392705468378829061
      // 0af: lload 2
      // 0b0: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: getfield a/uO.r La/aZ;
      // 0ba: iload 13
      // 0bc: i2l
      // 0bd: invokestatic a/aD.h (La/aZ;J)Z
      // 0c0: goto 0cd
      // 0c3: ldc2_w 392705468378829061
      // 0c6: lload 2
      // 0c7: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: ifne 0d1
      // 0d0: return
      // 0d1: aload 14
      // 0d3: invokeinterface a/aa.P ()Ljava/util/Collection; 1
      // 0d8: astore 15
      // 0da: aload 12
      // 0dc: ifnonnull 17c
      // 0df: aload 15
      // 0e1: invokeinterface java/util/Collection.size ()I 1
      // 0e6: aload 0
      // 0e7: getfield a/uO.J Ljava/util/List;
      // 0ea: invokeinterface java/util/List.size ()I 1
      // 0ef: if_icmpeq 175
      // 0f2: goto 0ff
      // 0f5: ldc2_w 392705468378829061
      // 0f8: lload 2
      // 0f9: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 15
      // 101: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 106: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/uO.lambda$onTick$0 (La/dH;)Ljava/util/UUID;, (La/dH;)Ljava/util/UUID; ]
      // 10b: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 110: invokestatic java/util/stream/Collectors.toSet ()Ljava/util/stream/Collector;
      // 113: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 118: checkcast java/util/Set
      // 11b: astore 16
      // 11d: aload 0
      // 11e: getfield a/uO.D Ljava/util/List;
      // 121: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 126: iload 4
      // 128: iload 5
      // 12a: aload 16
      // 12c: invokedynamic test (IILjava/util/Set;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/uO.lambda$onTick$1 (IILjava/util/Set;La/CEs;)Z, (La/CEs;)Z ]
      // 131: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 136: lload 8
      // 138: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/uO.lambda$onTick$2 (JLa/CEs;)Z, (La/CEs;)Z ]
      // 13d: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 142: aload 0
      // 143: invokedynamic accept (La/uO;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/uO.lambda$onTick$3 (La/CEs;)V, (La/CEs;)V ]
      // 148: invokeinterface java/util/stream/Stream.forEach (Ljava/util/function/Consumer;)V 2
      // 14d: aload 0
      // 14e: getfield a/uO.J Ljava/util/List;
      // 151: invokeinterface java/util/List.clear ()V 1
      // 156: aload 0
      // 157: getfield a/uO.J Ljava/util/List;
      // 15a: aload 15
      // 15c: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 161: pop
      // 162: aload 0
      // 163: lload 10
      // 165: bipush 1
      // 166: anewarray 364
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokevirtual a/uO.E ([Ljava/lang/Object;)V
      // 175: aload 0
      // 176: getfield a/uO.r La/aZ;
      // 179: invokevirtual a/aZ.W ()V
      // 17c: return
      // try (38 -> 43): 44 a/Pl
      // try (41 -> 52): 52 a/Pl
      // try (79 -> 84): 85 a/Pl
      // try (83 -> 94): 95 a/Pl
      // try (104 -> 112): 113 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         switch (gc.Q[var1.ordinal()]) {
            case 1:
               return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void x(cC var1, J var2, Dw var3) {
      long var4 = a ^ 62814446716363L;
      String[] var6 = c<"Ý">(-5051465599964386361L, var4);
      int var14;
      int var10000 = var14 = this.k();

      label126: {
         int var15;
         label132: {
            label124: {
               label133: {
                  try {
                     if (var6 != null) {
                        break label124;
                     }

                     if (var10000 != 0) {
                        break label133;
                     }
                  } catch (Pl var25) {
                     throw c<"Ý">(var25, -5051533430331773549L, var4);
                  }

                  var15 = var14 ^ b<"i">(10665, 8842281513031000205L ^ var4);

                  try {
                     if (var6 == null) {
                        break label132;
                     }
                  } catch (Pl var24) {
                     throw c<"Ý">(var24, -5051533430331773549L, var4);
                  }
               }

               try {
                  var10000 = var14 ^ b<"i">(32649, 5520949679903323791L ^ var4);
               } catch (Pl var18) {
                  throw c<"Ý">(var18, -5051533430331773549L, var4);
               }
            }

            var15 = var10000;

            try {
               if (var6 != null) {
                  break label126;
               }
            } catch (Pl var22) {
               throw c<"Ý">(var22, -5051533430331773549L, var4);
            }
         }

         label112:
         while (true) {
            switch (var15 ^ var14 ^ b<"i">(32649, 5520949679903323791L ^ var4)) {
               case 0:
                  var10000 = this.n.isEmpty();
                  if (var6 == null) {
                     var14 = var10000;
                     if (var10000 != 0) {
                        var15 = var14 ^ b<"i">(31313, 4616057502069470032L ^ var4);

                        try {
                           if (var6 == null) {
                              break;
                           }
                        } catch (Pl var23) {
                           throw c<"Ý">(var23, -5051533430331773549L, var4);
                        }
                     }

                     try {
                        var10000 = var14 ^ b<"i">(3786, 3589348735237572588L ^ var4);
                     } catch (Pl var17) {
                        throw c<"Ý">(var17, -5051533430331773549L, var4);
                     }
                  }

                  var15 = var10000;
                  if (var6 != null) {
                     return;
                  }
                  break;
               case 1:
                  break label112;
               case 2:
                  float var7 = var2.q();

                  od var10001;
                  CNW var10002;
                  label87: {
                     try {
                        var26 = br.P();
                        var10001 = C0b.k(this.z.C());
                        if (this.g.P()) {
                           var10002 = CNW.C;
                           break label87;
                        }
                     } catch (Pl var21) {
                        throw c<"Ý">(var21, -5051533430331773549L, var4);
                     }

                     var10002 = CNW.o;
                  }

                  float var10003;
                  label80: {
                     try {
                        if (this.g.P()) {
                           var10003 = 0.5F;
                           break label80;
                        }
                     } catch (Pl var20) {
                        throw c<"Ý">(var20, -5051533430331773549L, var4);
                     }

                     var10003 = 0.0F;
                  }

                  br var8 = var26.z(var10001, var10002, var10003);

                  for (jo var10 : this.n.values()) {
                     CEs var11 = var10.zi();
                     W5 var12 = var11.r();

                     try {
                        if (!ia.N().R().O().y(var12.Z, var12.p, var12.c, var12.U, var12.I, var12.D) && var6 == null) {
                           continue;
                        }
                     } catch (Pl var19) {
                        throw c<"Ý">(var19, -5051533430331773549L, var4);
                     }

                     EY var13 = var10.lc();
                     var3.J(() -> var13.A(var8).m(var7, var11));
                     if (var6 != null) {
                        break;
                     }
                  }

                  return;
               case 3:
                  return;
               default:
                  throw null;
            }
         }
      }

      try {
         ;
      } catch (Pl var16) {
         throw c<"Ý">(var16, -5051533430331773549L, var4);
      }
   }

   private void c(Object[] param1) {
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
      // 0c: getstatic a/uO.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5506461567056059976
      // 15: lload 2
      // 16: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 59
      // 23: getfield a/uO.M La/AQ;
      // 26: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 29: checkcast java/lang/Boolean
      // 2c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2f: ifne 51
      // 32: goto 3f
      // 35: ldc2_w 5506264389317269532
      // 38: lload 2
      // 39: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield a/uO.U La/Pw;
      // 43: invokevirtual a/Pw.A ()V
      // 46: return
      // 47: ldc2_w 5506264389317269532
      // 4a: lload 2
      // 4b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: getfield a/uO.U La/Pw;
      // 55: invokevirtual a/Pw.f ()V
      // 58: aload 0
      // 59: getfield a/uO.n Ljava/util/Map;
      // 5c: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 61: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 66: astore 5
      // 68: aload 5
      // 6a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 6f: ifeq f3
      // 72: aload 5
      // 74: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 79: checkcast a/jo
      // 7c: astore 6
      // 7e: aload 4
      // 80: aload 6
      // 82: invokevirtual a/jo.zi ()La/CEs;
      // 85: invokeinterface a/CEs.i ()Ljava/util/UUID; 1
      // 8a: astore 7
      // 8c: aload 6
      // 8e: invokevirtual a/jo.zi ()La/CEs;
      // 91: invokeinterface a/CEs.K ()La/RR; 1
      // 96: invokevirtual a/RR.u ()Ljava/lang/String;
      // 99: astore 8
      // 9b: lload 2
      // 9c: lconst_1
      // 9d: lcmp
      // 9e: ifle dd
      // a1: aload 0
      // a2: getfield a/uO.U La/Pw;
      // a5: aload 7
      // a7: invokevirtual java/util/UUID.getMostSignificantBits ()J
      // aa: aload 7
      // ac: invokevirtual java/util/UUID.getLeastSignificantBits ()J
      // af: lxor
      // b0: aload 6
      // b2: invokevirtual a/jo.zi ()La/CEs;
      // b5: invokeinterface a/CEs.f ()La/mz; 1
      // ba: dconst_0
      // bb: aload 0
      // bc: getfield a/uO.V La/bN;
      // bf: invokevirtual a/bN.O ()F
      // c2: f2d
      // c3: dconst_0
      // c4: invokevirtual a/mz.x (DDD)La/mz;
      // c7: invokevirtual a/Pw.W (JLa/mz;)Ljava/lang/Object;
      // ca: checkcast a/Ld
      // cd: aload 8
      // cf: invokevirtual a/Ld.M (Ljava/lang/String;)La/Ld;
      // d2: aload 8
      // d4: invokevirtual a/Ld.w (Ljava/lang/String;)La/Ld;
      // d7: pop
      // d8: ifnonnull fa
      // db: aload 4
      // dd: ifnull 68
      // e0: lload 2
      // e1: lconst_1
      // e2: lcmp
      // e3: iflt 7e
      // e6: goto f3
      // e9: ldc2_w 5506264389317269532
      // ec: lload 2
      // ed: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f2: athrow
      // f3: aload 0
      // f4: getfield a/uO.U La/Pw;
      // f7: invokevirtual a/Pw.L ()V
      // fa: return
      // try (16 -> 24): 25 a/Pl
      // try (19 -> 33): 33 a/Pl
      // try (66 -> 93): 98 a/Pl
   }

   @EventHandler
   public void Z(Yh param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uO.a J
      // 03: ldc2_w 16909356263390
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6624971578572573138
      // 0b: lload 2
      // 0c: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: invokevirtual a/uO.k ()Z
      // 17: ifne 25
      // 1a: return
      // 1b: ldc2_w 6624917492235276166
      // 1e: lload 2
      // 1f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: athrow
      // 25: aload 1
      // 26: aload 4
      // 28: ifnonnull 4d
      // 2b: invokevirtual a/Yh.b ()La/LD;
      // 2e: getstatic a/LD.z La/LD;
      // 31: if_acmpeq 4c
      // 34: goto 41
      // 37: ldc2_w 6624917492235276166
      // 3a: lload 2
      // 3b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: return
      // 42: ldc2_w 6624917492235276166
      // 45: lload 2
      // 46: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 1
      // 4d: invokevirtual a/Yh.W ()La/fS;
      // 50: aload 0
      // 51: getfield a/uO.o La/bE;
      // 54: invokevirtual a/bE.n ()La/fS;
      // 57: if_acmpne 70
      // 5a: aload 0
      // 5b: getfield a/uO.n Ljava/util/Map;
      // 5e: invokeinterface java/util/Map.clear ()V 1
      // 63: goto 70
      // 66: ldc2_w 6624917492235276166
      // 69: lload 2
      // 6a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: return
      // try (8 -> 12): 12 a/Pl
      // try (16 -> 22): 23 a/Pl
      // try (19 -> 28): 28 a/Pl
      // try (33 -> 41): 42 a/Pl
   }

   private void E(Object[] param1) {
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
      // 0c: getstatic a/uO.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5529445746070232734
      // 15: lload 2
      // 16: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 42
      // 23: invokevirtual a/uO.k ()Z
      // 26: ifne 41
      // 29: goto 36
      // 2c: ldc2_w 5529371730815719626
      // 2f: lload 2
      // 30: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w 5529371730815719626
      // 3a: lload 2
      // 3b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: getfield a/uO.D Ljava/util/List;
      // 45: invokeinterface java/util/List.clear ()V 1
      // 4a: invokestatic a/cB.u ()La/J;
      // 4d: invokevirtual a/J.X ()Ljava/util/List;
      // 50: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 55: astore 5
      // 57: aload 5
      // 59: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5e: ifeq b3
      // 61: aload 5
      // 63: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 68: checkcast a/O3
      // 6b: astore 6
      // 6d: aload 6
      // 6f: invokevirtual a/O3.S ()La/SI;
      // 72: astore 8
      // 74: aload 8
      // 76: aload 4
      // 78: ifnonnull 9d
      // 7b: instanceof a/CEs
      // 7e: ifeq ae
      // 81: goto 8e
      // 84: ldc2_w 5529371730815719626
      // 87: lload 2
      // 88: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 8
      // 90: goto 9d
      // 93: ldc2_w 5529371730815719626
      // 96: lload 2
      // 97: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: checkcast a/CEs
      // a0: astore 7
      // a2: aload 0
      // a3: getfield a/uO.D Ljava/util/List;
      // a6: aload 7
      // a8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // ad: pop
      // ae: aload 4
      // b0: ifnull 57
      // b3: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 27 a/Pl
      // try (48 -> 53): 54 a/Pl
      // try (51 -> 59): 60 a/Pl
   }

   static {
      a();
      long var11 = a ^ 82912727306653L;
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
      String var17 = "µ\u001bÏÓï\u0082/\u0090#U.B\u001dv\u0088\u0014\u0010u§?æyÛA\u0098\u009d\u0098ã\u0088\u008fAþø";
      int var19 = "µ\u001bÏÓï\u0082/\u0090#U.B\u001dv\u0088\u0014\u0010u§?æyÛA\u0098\u009d\u0098ã\u0088\u008fAþø".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            l = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[50];
            int var3 = 0;
            String var4 = "ãa®ÿH\u0085òÄ|s\u001eøü\u0094\u009a(\u008d`¿Iûë\u0000EV\u0004¨\u0081Ù\u0006¸Ô\\<ù¯\u0017Î+/]¹lû\u0084euj.§7\u0007^b®Í×ªLÁ\bcù4\u001d¶½\u000b\u009dî×\u0019ÅJÙ\u008d\u0085\u0003\u0010ÿ\u001b\u0001zl\u0088´\u0011Lc\u009e5\u008f\rí_øãÁ\u009aaÑqº£NÖf\u0089\u0001ñÂ6\u000bïYDÚ¤\u001d\u009a.\\7\u0089\u00184Ææç¼´fº<\u0096\u0088¨½ñ@\u0096É\u008aQØ\u0083\u008dL3\r\u000fD\u0094jÐ-k»ó£g_ò\u0015}B\u0010?ku¨:\u0094Æñ\u0007\u0097\u0086Ðt·NêPnë÷w\u0013$\bk \u0015[\u000e0n÷\n@äê\u008aV5\u0089³'W\u0081ªøïXfSØ,\u009a\u0082{\u0091\u009e\u0002sL2\u008b\u00984QDSÒõu¶0íô««k<-Lùãaâi\u0080Ùë\u0087®a\u001f»\u0088\u0007ÖÛµ\u0082®Ø]x¨éÚ¦jÀ}¦=°«b]\rô.3|æ*ÔÇôé$è5ï\u0004\u0019\u0004\u008f§\u001a´\u0006\u0085¿)GÛt\u0003y!¡Å-r\u001aq3\u0019\u0002åÜ\u0017±y94o\u0095£SOGR¹Sºïÿ\"×Jß\u009e÷\u008a.>\u0013mð\u0095«®ÒøåÉ±:M¬n¨Ð\u0095$}x(ç\u008c\u0011O\u009f£´\u0099E\u008a";
            int var5 = "ãa®ÿH\u0085òÄ|s\u001eøü\u0094\u009a(\u008d`¿Iûë\u0000EV\u0004¨\u0081Ù\u0006¸Ô\\<ù¯\u0017Î+/]¹lû\u0084euj.§7\u0007^b®Í×ªLÁ\bcù4\u001d¶½\u000b\u009dî×\u0019ÅJÙ\u008d\u0085\u0003\u0010ÿ\u001b\u0001zl\u0088´\u0011Lc\u009e5\u008f\rí_øãÁ\u009aaÑqº£NÖf\u0089\u0001ñÂ6\u000bïYDÚ¤\u001d\u009a.\\7\u0089\u00184Ææç¼´fº<\u0096\u0088¨½ñ@\u0096É\u008aQØ\u0083\u008dL3\r\u000fD\u0094jÐ-k»ó£g_ò\u0015}B\u0010?ku¨:\u0094Æñ\u0007\u0097\u0086Ðt·NêPnë÷w\u0013$\bk \u0015[\u000e0n÷\n@äê\u008aV5\u0089³'W\u0081ªøïXfSØ,\u009a\u0082{\u0091\u009e\u0002sL2\u008b\u00984QDSÒõu¶0íô««k<-Lùãaâi\u0080Ùë\u0087®a\u001f»\u0088\u0007ÖÛµ\u0082®Ø]x¨éÚ¦jÀ}¦=°«b]\rô.3|æ*ÔÇôé$è5ï\u0004\u0019\u0004\u008f§\u001a´\u0006\u0085¿)GÛt\u0003y!¡Å-r\u001aq3\u0019\u0002åÜ\u0017±y94o\u0095£SOGR¹Sºïÿ\"×Jß\u009e÷\u008a.>\u0013mð\u0095«®ÒøåÉ±:M¬n¨Ð\u0095$}x(ç\u008c\u0011O\u009f£´\u0099E\u008a"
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
                           h = var6;
                           j = new ConcurrentHashMap();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "Ð Ð\u008b~Êu_<}\u0016A´÷Ü\u0001";
                        var5 = "Ð Ð\u008b~Êu_<}\u0016A´÷Ü\u0001".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25806;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/uO", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/uO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28900;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/uO", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/uO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 60;
         case 2 -> 63;
         case 3 -> 18;
         case 4 -> 21;
         case 5 -> 29;
         case 6 -> 28;
         case 7 -> 45;
         case 8 -> 53;
         case 9 -> 42;
         case 10 -> 12;
         case 11 -> 17;
         case 12 -> 49;
         case 13 -> 16;
         case 14 -> 23;
         case 15 -> 30;
         case 16 -> 14;
         case 17 -> 46;
         case 18 -> 0;
         case 19 -> 57;
         case 20 -> 35;
         case 21 -> 48;
         case 22 -> 39;
         case 23 -> 32;
         case 24 -> 34;
         case 25 -> 13;
         case 26 -> 44;
         case 27 -> 41;
         case 28 -> 31;
         case 29 -> 10;
         case 30 -> 3;
         case 31 -> 7;
         case 32 -> 40;
         case 33 -> 50;
         case 34 -> 26;
         case 35 -> 15;
         case 36 -> 43;
         case 37 -> 24;
         case 38 -> 51;
         case 39 -> 47;
         case 40 -> 54;
         case 41 -> 4;
         case 42 -> 58;
         case 43 -> 52;
         case 44 -> 59;
         case 45 -> 19;
         case 46 -> 6;
         case 47 -> 61;
         case 48 -> 20;
         case 49 -> 33;
         case 50 -> 1;
         case 51 -> 2;
         case 52 -> 55;
         case 53 -> 27;
         case 54 -> 25;
         case 55 -> 9;
         case 56 -> 62;
         case 57 -> 37;
         case 58 -> 36;
         case 59 -> 11;
         case 60 -> 56;
         case 61 -> 8;
         case 62 -> 22;
         default -> 38;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      p[0] = "#W\u0004}";
      p[1] = "~\f|o";
      p[2] = "&\u001dH\u000b";
      p[3] = "thDH-_\u0001HOG<\u0010|P\\@5Y\u0014";
      p[4] = "FKw~XOMDf19AFObk";
      p[5] = "c\u0019d\fv\b#\r`u\u007fe!\b3\u0010r]fIcuk\u001dl\u0015gM,\\<p";
      p[6] = "/\u001b\u001a>|mi_\u0011i\u0016v\u0016^D?vxr\u0005\u000f?(\u0015";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, uO.class.getClassLoader());
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(320017859417560L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(320017859417560L, 0L);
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
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(320017859417560L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 236 && var8 != 'Z' && var8 != 248 && var8 != 'H') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/uO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
