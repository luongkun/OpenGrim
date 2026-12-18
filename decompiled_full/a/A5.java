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
import org.jspecify.annotations.Nullable;

public class A5 extends AU {
   private final bZ O;
   private final ri d;
   private final ri K;
   private final bN E;
   private final bN T;
   private final bN A;
   private final AQ v;
   private final AG Z;
   private @Nullable ih s;
   private @Nullable CEj i;
   private static final long a = odd.MD(MethodHandles.lookup().lookupClass());
   private static final String[] q;
   private static final ConcurrentMap t;
   private static final Map w = new HashMap(13);
   private static final long[] x;
   private static final ConcurrentMap z;
   private static final Map C;
   private static final Object[] G = new Object[7];
   private static final String[] H = new String[7];

   public A5(xr var1, N9 var2) {
      long var3 = a ^ 43720736261499L;
      super(var1, var2);
      int[] var10003 = new int[d<"k">(30127, 1544781655843258947L ^ var3)];
      var10003[0] = d<"k">(11833, 7966687498340997574L ^ var3);
      var10003[1] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10003[2] = d<"k">(2761, 5640090504694152487L ^ var3);
      var10003[3] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10003[4] = d<"k">(4846, 3607114750105756946L ^ var3);
      var10003[5] = d<"k">(16510, 5950891273042950038L ^ var3);
      var10003[d<"k">(15526, 848971676446755679L ^ var3)] = d<"k">(16234, 4203609275461404818L ^ var3);
      var10003[d<"k">(14284, 8909914305399390271L ^ var3)] = d<"k">(21580, 4155375832161444755L ^ var3);
      var10003[d<"k">(11526, 4775939849279412972L ^ var3)] = d<"k">(31392, 1795570824716275068L ^ var3);
      var10003[d<"k">(6350, 8883177334717919029L ^ var3)] = d<"k">(7966, 8202947403992377582L ^ var3);
      this.O = new bZ(N9.N(var10003));
      bZ var5 = this.O;
      int[] var10004 = new int[d<"k">(15526, 848971676446755679L ^ var3)];
      var10004[0] = d<"k">(11374, 3319278691092503450L ^ var3);
      var10004[1] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10004[2] = d<"k">(8690, 6306895040839947798L ^ var3);
      var10004[3] = d<"k">(13899, 8754666359917150649L ^ var3);
      var10004[4] = d<"k">(13240, 7521638642971444318L ^ var3);
      var10004[5] = d<"k">(7966, 8202947403992377582L ^ var3);
      this.d = new ri(var5, N9.N(var10004));
      this.K = new ri(
         this.O,
         N9.N(
            new int[]{
               d<"k">(11374, 3319278691092503450L ^ var3),
               d<"k">(11415, 6418610920052464482L ^ var3),
               d<"k">(13240, 7521638642971444318L ^ var3),
               d<"k">(31465, 2186931049941650696L ^ var3),
               d<"k">(4846, 3607114750105756946L ^ var3)
            }
         )
      );
      this.E = new bN(
            N9.N(new int[]{d<"k">(13326, 8130159215891710963L ^ var3), d<"k">(11449, 1134672456739527508L ^ var3), d<"k">(8519, 5227594264506963632L ^ var3)})
         )
         .N(1.0)
         .j(10.0)
         .B(180.0)
         .F(90.0)
         .P(c<"i">(2462, 3920498537381269634L ^ var3));
      var10003 = new int[d<"k">(6350, 8883177334717919029L ^ var3)];
      var10003[0] = d<"k">(15084, 7867246824821132556L ^ var3);
      var10003[1] = d<"k">(26084, 1405760644406825487L ^ var3);
      var10003[2] = d<"k">(30609, 4430089028979736696L ^ var3);
      var10003[3] = d<"k">(16510, 5950891273042950038L ^ var3);
      var10003[4] = d<"k">(11833, 7966687498340997574L ^ var3);
      var10003[5] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10003[d<"k">(15526, 848971676446755679L ^ var3)] = d<"k">(2761, 5640090504694152487L ^ var3);
      var10003[d<"k">(14284, 8909914305399390271L ^ var3)] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10003[d<"k">(11526, 4775939849279412972L ^ var3)] = d<"k">(4846, 3607114750105756946L ^ var3);
      this.T = new bN(N9.N(var10003)).N(1.0).j(10.0).B(180.0).F(90.0).P(c<"i">(2462, 3920498537381269634L ^ var3));
      var10003 = new int[d<"k">(2748, 1491173600893844827L ^ var3)];
      var10003[0] = d<"k">(12929, 4841986672240166254L ^ var3);
      var10003[1] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10003[2] = d<"k">(4846, 3607114750105756946L ^ var3);
      var10003[3] = d<"k">(14319, 289380629723578378L ^ var3);
      var10003[4] = d<"k">(1173, 4954952637562434404L ^ var3);
      var10003[5] = d<"k">(16510, 5950891273042950038L ^ var3);
      var10003[d<"k">(15526, 848971676446755679L ^ var3)] = d<"k">(11833, 7966687498340997574L ^ var3);
      var10003[d<"k">(14284, 8909914305399390271L ^ var3)] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10003[d<"k">(11526, 4775939849279412972L ^ var3)] = d<"k">(2761, 5640090504694152487L ^ var3);
      var10003[d<"k">(6350, 8883177334717919029L ^ var3)] = d<"k">(31465, 2186931049941650696L ^ var3);
      var10003[d<"k">(30127, 1544781655843258947L ^ var3)] = d<"k">(4846, 3607114750105756946L ^ var3);
      this.A = new bN(N9.N(var10003)).N(1.0).j(10.0).B(180.0).F(45.0).P(c<"i">(2462, 3920498537381269634L ^ var3));
      var10003 = new int[d<"k">(11526, 4775939849279412972L ^ var3)];
      var10003[0] = d<"k">(7100, 4449278290324597826L ^ var3);
      var10003[1] = d<"k">(21739, 1123442205356122889L ^ var3);
      var10003[2] = d<"k">(26084, 1405760644406825487L ^ var3);
      var10003[3] = d<"k">(30609, 4430089028979736696L ^ var3);
      var10003[4] = d<"k">(16510, 5950891273042950038L ^ var3);
      var10003[5] = d<"k">(13326, 8130159215891710963L ^ var3);
      var10003[d<"k">(15526, 848971676446755679L ^ var3)] = d<"k">(11449, 1134672456739527508L ^ var3);
      var10003[d<"k">(14284, 8909914305399390271L ^ var3)] = d<"k">(8519, 5227594264506963632L ^ var3);
      this.v = new AQ(N9.N(var10003));
      var10003 = new int[d<"k">(11536, 4431193816107915981L ^ var3)];
      var10003[0] = d<"k">(7100, 4449278290324597826L ^ var3);
      var10003[1] = d<"k">(21739, 1123442205356122889L ^ var3);
      var10003[2] = d<"k">(26084, 1405760644406825487L ^ var3);
      var10003[3] = d<"k">(30609, 4430089028979736696L ^ var3);
      var10003[4] = d<"k">(16510, 5950891273042950038L ^ var3);
      var10003[5] = d<"k">(13326, 8130159215891710963L ^ var3);
      var10003[d<"k">(15526, 848971676446755679L ^ var3)] = d<"k">(11449, 1134672456739527508L ^ var3);
      var10003[d<"k">(14284, 8909914305399390271L ^ var3)] = d<"k">(8519, 5227594264506963632L ^ var3);
      var10003[d<"k">(11526, 4775939849279412972L ^ var3)] = d<"k">(16510, 5950891273042950038L ^ var3);
      var10003[d<"k">(6350, 8883177334717919029L ^ var3)] = d<"k">(25071, 2744605708022240789L ^ var3);
      var10003[d<"k">(30127, 1544781655843258947L ^ var3)] = d<"k">(21580, 4155375832161444755L ^ var3);
      var10003[d<"k">(2748, 1491173600893844827L ^ var3)] = d<"k">(13240, 7521638642971444318L ^ var3);
      var10003[d<"k">(13374, 3339886963742573512L ^ var3)] = d<"k">(21580, 4155375832161444755L ^ var3);
      var10003[d<"k">(4327, 5185523216392562436L ^ var3)] = d<"k">(21739, 1123442205356122889L ^ var3);
      this.Z = new AG(N9.N(var10003)).Y(_P.y().e().z());
      this.E.P(this.d::P);
      this.T.P(this.K::P);
      this.A.P(this.K::P);
      this.Z.P(this.v::f);
      AY[] var10001 = new AY[d<"k">(15526, 848971676446755679L ^ var3)];
      var10001[0] = this.O;
      var10001[1] = this.E;
      var10001[2] = this.T;
      var10001[3] = this.A;
      var10001[4] = this.v;
      var10001[5] = this.Z;
      this.u(var10001);
   }

   public boolean b(SI var1) {
      try {
         if (var1 == null) {
            return false;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return this.s(TU.S(var1.M()));
   }

   public boolean g(mz param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A5.a J
      // 03: ldc2_w 7282651506689
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2080405219829807005
      // 0b: lload 2
      // 0c: invokedynamic ó (JJ)[La/AY; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: ifnull 45
      // 17: aload 0
      // 18: aload 1
      // 19: invokestatic a/TU.S (La/mz;)La/TU;
      // 1c: invokevirtual a/A5.s (La/TU;)Z
      // 1f: aload 4
      // 21: ifnonnull 42
      // 24: goto 31
      // 27: ldc2_w 2080637575998730473
      // 2a: lload 2
      // 2b: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: ifeq 45
      // 34: goto 41
      // 37: ldc2_w 2080637575998730473
      // 3a: lload 2
      // 3b: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: bipush 1
      // 42: goto 46
      // 45: bipush 0
      // 46: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (10 -> 22): 23 a/Pl
   }

   public boolean s(TU param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A5.a J
      // 03: ldc2_w 68651803802665
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3965651014569614411
      // 0b: lload 2
      // 0c: invokedynamic ó (JJ)[La/AY; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: invokevirtual a/A5.F ()Z
      // 17: aload 4
      // 19: ifnonnull 2d
      // 1c: ifne 2e
      // 1f: goto 2c
      // 22: ldc2_w -3965472018039561023
      // 25: lload 2
      // 26: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 1
      // 2d: ireturn
      // 2e: aload 1
      // 2f: ifnull 5c
      // 32: getstatic a/an.L La/mx;
      // 35: aload 4
      // 37: ifnonnull 6b
      // 3a: goto 47
      // 3d: ldc2_w -3965472018039561023
      // 40: lload 2
      // 41: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: invokeinterface a/mx.B ()La/z1; 1
      // 4c: ifnonnull 68
      // 4f: goto 5c
      // 52: ldc2_w -3965472018039561023
      // 55: lload 2
      // 56: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: bipush 0
      // 5d: ireturn
      // 5e: ldc2_w -3965472018039561023
      // 61: lload 2
      // 62: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: getstatic a/an.L La/mx;
      // 6b: invokeinterface a/mx.B ()La/z1; 1
      // 70: invokestatic a/TU.S (La/SI;)La/TU;
      // 73: aload 1
      // 74: aload 0
      // 75: getfield a/A5.K La/ri;
      // 78: invokevirtual a/ri.P ()Z
      // 7b: aload 0
      // 7c: getfield a/A5.E La/bN;
      // 7f: invokevirtual a/bN.O ()F
      // 82: aload 0
      // 83: getfield a/A5.T La/bN;
      // 86: invokevirtual a/bN.O ()F
      // 89: aload 0
      // 8a: getfield a/A5.A La/bN;
      // 8d: invokevirtual a/bN.O ()F
      // 90: invokestatic a/A5.H (La/TU;La/TU;ZFFF)Z
      // 93: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (20 -> 25): 26 a/Pl
      // try (22 -> 32): 33 a/Pl
      // try (30 -> 39): 39 a/Pl
   }

   public void X(_F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/A5.a J
      // 003: ldc2_w 93668615434389
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 97458406659888
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -8913953895147540727
      // 014: lload 2
      // 015: invokedynamic ó (JJ)[La/AY; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 0
      // 01d: aload 6
      // 01f: ifnonnull 04e
      // 022: invokevirtual a/A5.L ()Ljava/util/function/Supplier;
      // 025: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 02a: checkcast java/lang/Boolean
      // 02d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 030: ifeq 0b2
      // 033: goto 040
      // 036: ldc2_w -8913824924302546819
      // 039: lload 2
      // 03a: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aload 0
      // 041: goto 04e
      // 044: ldc2_w -8913824924302546819
      // 047: lload 2
      // 048: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 6
      // 050: ifnonnull 07a
      // 053: invokevirtual a/A5.F ()Z
      // 056: ifeq 0b2
      // 059: goto 066
      // 05c: ldc2_w -8913824924302546819
      // 05f: lload 2
      // 060: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: getfield a/A5.v La/AQ;
      // 06a: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 06d: goto 07a
      // 070: ldc2_w -8913824924302546819
      // 073: lload 2
      // 074: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: checkcast java/lang/Boolean
      // 07d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 080: ifeq 0b2
      // 083: getstatic a/an.L La/mx;
      // 086: invokeinterface a/mx.B ()La/z1; 1
      // 08b: ifnull 0b2
      // 08e: goto 09b
      // 091: ldc2_w -8913824924302546819
      // 094: lload 2
      // 095: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 0
      // 09c: getfield a/A5.K La/ri;
      // 09f: invokevirtual a/ri.P ()Z
      // 0a2: ifeq 0bd
      // 0a5: goto 0b2
      // 0a8: ldc2_w -8913824924302546819
      // 0ab: lload 2
      // 0ac: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: return
      // 0b3: ldc2_w -8913824924302546819
      // 0b6: lload 2
      // 0b7: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: invokestatic a/G6.y ()La/nW;
      // 0c0: astore 7
      // 0c2: aload 6
      // 0c4: invokestatic a/ia.N ()La/ia;
      // 0c7: invokeinterface a/ia.R ()La/nf; 1
      // 0cc: invokeinterface a/nf.X ()F 1
      // 0d1: fstore 8
      // 0d3: ifnonnull 141
      // 0d6: fload 8
      // 0d8: fconst_0
      // 0d9: fcmpg
      // 0da: ifgt 0fa
      // 0dd: goto 0ea
      // 0e0: ldc2_w -8913824924302546819
      // 0e3: lload 2
      // 0e4: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: invokestatic a/ia.N ()La/ia;
      // 0ed: invokeinterface a/ia.L ()La/QK; 1
      // 0f2: invokeinterface a/QK.h ()I 1
      // 0f7: i2f
      // 0f8: fstore 8
      // 0fa: aload 0
      // 0fb: aload 1
      // 0fc: aload 7
      // 0fe: aload 0
      // 0ff: getfield a/A5.E La/bN;
      // 102: invokevirtual a/bN.O ()F
      // 105: fload 8
      // 107: aload 7
      // 109: invokevirtual a/nW.s8 ()F
      // 10c: invokestatic a/A5.y (FFF)F
      // 10f: lload 4
      // 111: dup2_x1
      // 112: pop2
      // 113: aload 0
      // 114: getfield a/A5.Z La/AG;
      // 117: invokevirtual a/AG.C ()La/pD;
      // 11a: bipush 5
      // 11b: anewarray 401
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 4
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 128: bipush 3
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 131: bipush 2
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: bipush 1
      // 137: swap
      // 138: aastore
      // 139: dup_x1
      // 13a: swap
      // 13b: bipush 0
      // 13c: swap
      // 13d: aastore
      // 13e: invokevirtual a/A5.I ([Ljava/lang/Object;)V
      // 141: return
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 28): 29 a/Pl
      // try (33 -> 37): 38 a/Pl
      // try (35 -> 45): 46 a/Pl
      // try (50 -> 56): 57 a/Pl
      // try (53 -> 65): 66 a/Pl
      // try (61 -> 71): 71 a/Pl
      // try (82 -> 87): 88 a/Pl
   }

   public static boolean H(TU param0, TU param1, boolean param2, float param3, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A5.a J
      // 03: ldc2_w 92369005151560
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -5650250498268964140
      // 0c: lload 6
      // 0e: invokedynamic ó (JJ)[La/AY; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: iload 2
      // 16: aload 8
      // 18: ifnonnull 90
      // 1b: ifeq 89
      // 1e: goto 2c
      // 21: ldc2_w -5650123864930427488
      // 24: lload 6
      // 26: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: aload 1
      // 2e: invokestatic a/F7.I (La/TU;La/TU;)La/TU;
      // 31: astore 9
      // 33: aload 9
      // 35: invokevirtual a/TU.b ()F
      // 38: invokestatic java/lang/Math.abs (F)F
      // 3b: fload 4
      // 3d: aload 8
      // 3f: ifnonnull 6c
      // 42: fcmpg
      // 43: ifgt 87
      // 46: goto 54
      // 49: ldc2_w -5650123864930427488
      // 4c: lload 6
      // 4e: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 9
      // 56: invokevirtual a/TU.i ()F
      // 59: invokestatic java/lang/Math.abs (F)F
      // 5c: fload 5
      // 5e: goto 6c
      // 61: ldc2_w -5650123864930427488
      // 64: lload 6
      // 66: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: fcmpg
      // 6d: aload 8
      // 6f: ifnonnull 84
      // 72: ifgt 87
      // 75: goto 83
      // 78: ldc2_w -5650123864930427488
      // 7b: lload 6
      // 7d: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: bipush 1
      // 84: goto 88
      // 87: bipush 0
      // 88: ireturn
      // 89: aload 0
      // 8a: aload 1
      // 8b: invokestatic a/A5.M (La/TU;La/TU;)F
      // 8e: fload 3
      // 8f: fcmpg
      // 90: aload 8
      // 92: ifnonnull a7
      // 95: ifgt aa
      // 98: goto a6
      // 9b: ldc2_w -5650123864930427488
      // 9e: lload 6
      // a0: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: bipush 1
      // a7: goto ab
      // aa: bipush 0
      // ab: ireturn
      // try (8 -> 12): 13 a/Pl
      // try (21 -> 29): 30 a/Pl
      // try (27 -> 38): 39 a/Pl
      // try (43 -> 47): 48 a/Pl
      // try (61 -> 64): 65 a/Pl
   }

   public static float M(TU var0, TU var1) {
      double var2 = wK.o(var0.s().J(var1.s()), -1.0, 1.0);
      return (float)Math.toDegrees(Math.acos(var2));
   }

   public static float y(float param0, float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A5.a J
      // 03: ldc2_w 3975047553149
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1487050463101976545
      // 0b: lload 3
      // 0c: invokedynamic ó (JJ)[La/AY; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: fload 0
      // 14: aload 5
      // 16: ifnonnull 87
      // 19: ldc_w 90.0
      // 1c: fcmpl
      // 1d: ifge 77
      // 20: goto 2d
      // 23: ldc2_w 1487293814387046549
      // 26: lload 3
      // 27: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: fload 1
      // 2e: aload 5
      // 30: ifnonnull 87
      // 33: goto 40
      // 36: ldc2_w 1487293814387046549
      // 39: lload 3
      // 3a: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: fconst_0
      // 41: fcmpg
      // 42: ifle 77
      // 45: goto 52
      // 48: ldc2_w 1487293814387046549
      // 4b: lload 3
      // 4c: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: fload 2
      // 53: aload 5
      // 55: ifnonnull 89
      // 58: goto 65
      // 5b: ldc2_w 1487293814387046549
      // 5e: lload 3
      // 5f: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: fconst_0
      // 66: fcmpg
      // 67: ifgt 88
      // 6a: goto 77
      // 6d: ldc2_w 1487293814387046549
      // 70: lload 3
      // 71: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ldc_w Infinity
      // 7a: goto 87
      // 7d: ldc2_w 1487293814387046549
      // 80: lload 3
      // 81: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: freturn
      // 88: fload 2
      // 89: f2d
      // 8a: ldc2_w 2.0
      // 8d: ddiv
      // 8e: fload 1
      // 8f: fconst_2
      // 90: fdiv
      // 91: f2d
      // 92: invokestatic java/lang/Math.toRadians (D)D
      // 95: invokestatic java/lang/Math.tan (D)D
      // 98: ddiv
      // 99: dstore 6
      // 9b: dload 6
      // 9d: fload 0
      // 9e: f2d
      // 9f: invokestatic java/lang/Math.toRadians (D)D
      // a2: invokestatic java/lang/Math.tan (D)D
      // a5: dmul
      // a6: d2f
      // a7: freturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (19 -> 30): 31 a/Pl
      // try (27 -> 38): 39 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (43 -> 52): 53 a/Pl
   }

   private void I(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 6
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast a/pD
      // 012: astore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/nW
      // 019: astore 4
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Float
      // 021: invokevirtual java/lang/Float.floatValue ()F
      // 024: fstore 5
      // 026: pop
      // 027: getstatic a/A5.a J
      // 02a: lload 6
      // 02c: lxor
      // 02d: lstore 6
      // 02f: lload 6
      // 031: dup2
      // 032: ldc2_w 131015645391856
      // 035: lxor
      // 036: lstore 8
      // 038: pop2
      // 039: ldc2_w 2856490921350909158
      // 03c: lload 6
      // 03e: invokedynamic ó (JJ)[La/AY; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 4
      // 045: invokevirtual a/nW.sY ()F
      // 048: fconst_2
      // 049: fdiv
      // 04a: fstore 11
      // 04c: astore 10
      // 04e: aload 4
      // 050: invokevirtual a/nW.s8 ()F
      // 053: fconst_2
      // 054: fdiv
      // 055: fstore 12
      // 057: fload 5
      // 059: aload 10
      // 05b: ifnonnull 082
      // 05e: invokestatic java/lang/Float.isFinite (F)Z
      // 061: ifeq 090
      // 064: goto 072
      // 067: ldc2_w 2856608207732132754
      // 06a: lload 6
      // 06c: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: fload 5
      // 074: goto 082
      // 077: ldc2_w 2856608207732132754
      // 07a: lload 6
      // 07c: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: f2d
      // 083: fload 11
      // 085: f2d
      // 086: fload 12
      // 088: f2d
      // 089: invokestatic java/lang/Math.hypot (DD)D
      // 08c: dcmpl
      // 08d: ifle 09c
      // 090: return
      // 091: ldc2_w 2856608207732132754
      // 094: lload 6
      // 096: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 0
      // 09d: getfield a/A5.s La/ih;
      // 0a0: astore 13
      // 0a2: aload 10
      // 0a4: aload 0
      // 0a5: getfield a/A5.i La/CEj;
      // 0a8: astore 14
      // 0aa: ifnonnull 12f
      // 0ad: aload 13
      // 0af: lload 6
      // 0b1: lconst_0
      // 0b2: lcmp
      // 0b3: ifle 116
      // 0b6: ifnull 0f4
      // 0b9: goto 0c7
      // 0bc: ldc2_w 2856608207732132754
      // 0bf: lload 6
      // 0c1: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 14
      // 0c9: aload 10
      // 0cb: lload 6
      // 0cd: lconst_0
      // 0ce: lcmp
      // 0cf: iflt 16a
      // 0d2: ifnonnull 137
      // 0d5: goto 0e3
      // 0d8: ldc2_w 2856608207732132754
      // 0db: lload 6
      // 0dd: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifnonnull 135
      // 0e6: goto 0f4
      // 0e9: ldc2_w 2856608207732132754
      // 0ec: lload 6
      // 0ee: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/A5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: new a/ih
      // 0f7: dup
      // 0f8: invokestatic a/_P.M ()La/gF;
      // 0fb: invokestatic a/_P.U ()La/Fv;
      // 0fe: invokespecial a/ih.<init> (La/gF;La/Fv;)V
      // 101: astore 13
      // 103: new a/CEj
      // 106: dup
      // 107: aload 13
      // 109: invokevirtual a/ih.L ()La/Pe;
      // 10c: invokevirtual a/Pe.e ()La/Uj;
      // 10f: invokespecial a/CEj.<init> (La/Uj;)V
      // 112: astore 14
      // 114: aload 13
      // 116: sipush 1542
      // 119: ldc2_w 3992582260150552858
      // 11c: lload 6
      // 11e: lxor
      // 11f: invokedynamic i (IJ)Ljava/lang/String; bsm=a/A5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 14
      // 126: invokevirtual a/ih.O (Ljava/lang/String;Ljava/lang/Object;)V
      // 129: aload 0
      // 12a: aload 13
      // 12c: putfield a/A5.s La/ih;
      // 12f: aload 0
      // 130: aload 14
      // 132: putfield a/A5.i La/CEj;
      // 135: aload 14
      // 137: fload 11
      // 139: fload 12
      // 13b: lload 8
      // 13d: fload 5
      // 13f: aload 2
      // 140: bipush 5
      // 141: anewarray 401
      // 144: dup_x1
      // 145: swap
      // 146: bipush 4
      // 147: swap
      // 148: aastore
      // 149: dup_x1
      // 14a: swap
      // 14b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14e: bipush 3
      // 14f: swap
      // 150: aastore
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 157: bipush 2
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 15f: bipush 1
      // 160: swap
      // 161: aastore
      // 162: dup_x1
      // 163: swap
      // 164: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 167: bipush 0
      // 168: swap
      // 169: aastore
      // 16a: invokevirtual a/CEj.i ([Ljava/lang/Object;)V
      // 16d: aload 13
      // 16f: aload 1
      // 170: bipush 0
      // 171: aaload
      // 172: checkcast a/_F
      // 175: invokevirtual a/ih.q (La/_F;)V
      // 178: return
      // try (48 -> 53): 54 a/Pl
      // try (51 -> 59): 60 a/Pl
      // try (64 -> 73): 73 a/Pl
      // try (84 -> 91): 92 a/Pl
      // try (85 -> 103): 104 a/Pl
      // try (96 -> 109): 110 a/Pl
   }

   @Generated
   public bZ h() {
      return this.O;
   }

   @Generated
   public ri A() {
      return this.d;
   }

   @Generated
   public ri X() {
      return this.K;
   }

   @Generated
   public bN l() {
      return this.E;
   }

   @Generated
   public bN E() {
      return this.T;
   }

   @Generated
   public bN v() {
      return this.A;
   }

   @Generated
   public AQ b() {
      return this.v;
   }

   @Generated
   public AG l() {
      return this.Z;
   }

   static {
      a();
      long var11 = a ^ 55269300350210L;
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
      String var17 = "SÅÝ\u0017XÐrÝäá\rKL¹\u001a\u00828§<\u0096\u0006sm.LÆ2ñÑì¹1\u0010'G\u0006\u0003äëÔ/\u0082+\b¦`a\u00072";
      int var19 = "SÅÝ\u0017XÐrÝäá\rKL¹\u001a\u00828§<\u0096\u0006sm.LÆ2ñÑì¹1\u0010'G\u0006\u0003äëÔ/\u0082+\b¦`a\u00072".length();
      char var16 = ' ';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = c(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            q = var20;
            t = new ConcurrentHashMap();
            C = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[35];
            int var3 = 0;
            String var4 = "¹1¥ç\u0000]\u001f±¼\rÏ+VdS\u0091\u000e¸p¡Þ\u008eÎ\u0082È\u0080\u0018%[÷\u009e\u00905¨Àïk\u0081s$FYÃÀÜçªñ¸s¯\u0018\u008fò\u0005íÏ®£\u0005y·®Ök\u001b4\u009a«¢Ó\u0089\u008a£41\u001fÖ\u001f¢ñ-ëMÙ\u0096iYµ¥\u0082ý5_\nÌ\u0086oòÊ\u0014ñ\u001d\u0018\u0011Á]ðµ¥i\u009d\u009bWÏ.y³,BÎ\u0098?Oáø\u000e\u0001OþåIu¸»ü\u0013à\u0017\u009côÞPÎßT®Bêôbä\u0005ç\u0098²RëXtÇæ\u0003®h/\\'øÉk\u0018>_.])4ù\u008c\u0096Ø¶\u00adóº²ª\u0089ÑÝ\u0016\u0084èGl\u009aà\u0017÷î\u0099±{\\Å\u009c\u0098d\u008aC\u0086\u001dt\u001e`æ-1H.\u0011F\u00064/ý¾¼·Æ~#·ú#3\u0097@\u009b9å·kCvl5\u001d-Y&Ãù#fEeñ>\u0003\u0084#'";
            int var5 = "¹1¥ç\u0000]\u001f±¼\rÏ+VdS\u0091\u000e¸p¡Þ\u008eÎ\u0082È\u0080\u0018%[÷\u009e\u00905¨Àïk\u0081s$FYÃÀÜçªñ¸s¯\u0018\u008fò\u0005íÏ®£\u0005y·®Ök\u001b4\u009a«¢Ó\u0089\u008a£41\u001fÖ\u001f¢ñ-ëMÙ\u0096iYµ¥\u0082ý5_\nÌ\u0086oòÊ\u0014ñ\u001d\u0018\u0011Á]ðµ¥i\u009d\u009bWÏ.y³,BÎ\u0098?Oáø\u000e\u0001OþåIu¸»ü\u0013à\u0017\u009côÞPÎßT®Bêôbä\u0005ç\u0098²RëXtÇæ\u0003®h/\\'øÉk\u0018>_.])4ù\u008c\u0096Ø¶\u00adóº²ª\u0089ÑÝ\u0016\u0084èGl\u009aà\u0017÷î\u0099±{\\Å\u009c\u0098d\u008aC\u0086\u001dt\u001e`æ-1H.\u0011F\u00064/ý¾¼·Æ~#·ú#3\u0097@\u009b9å·kCvl5\u001d-Y&Ãù#fEeñ>\u0003\u0084#'"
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
                           x = var6;
                           z = new ConcurrentHashMap();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "`©\u009f°?¼\u0018Waàº\u0012v\bD\u0010";
                        var5 = "`©\u009f°?¼\u0018Waàº\u0012v\bD\u0010".length();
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

   private static String c(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26809;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = t.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])w.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            w.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/A5", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = q[var5].getBytes("ISO-8859-1");
      String var13 = c(((Cipher)var4[0]).doFinal(var9));
      var10000 = t.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String c(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/A5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18009;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = z.get(var14);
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
      long var5 = x[var3];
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
      Object[] var9 = (Object[])C.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            C.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/A5", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = z.putIfAbsent(var14, var17);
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

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/A5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (H[var4] != null) {
         return var4;
      }

      Object var5 = G[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 7;
         case 2 -> 19;
         case 3 -> 42;
         case 4 -> 2;
         case 5 -> 58;
         case 6 -> 9;
         case 7 -> 20;
         case 8 -> 12;
         case 9 -> 61;
         case 10 -> 32;
         case 11 -> 6;
         case 12 -> 22;
         case 13 -> 53;
         case 14 -> 3;
         case 15 -> 44;
         case 16 -> 40;
         case 17 -> 52;
         case 18 -> 47;
         case 19 -> 39;
         case 20 -> 43;
         case 21 -> 18;
         case 22 -> 23;
         case 23 -> 36;
         case 24 -> 17;
         case 25 -> 0;
         case 26 -> 56;
         case 27 -> 49;
         case 28 -> 31;
         case 29 -> 38;
         case 30 -> 24;
         case 31 -> 25;
         case 32 -> 46;
         case 33 -> 33;
         case 34 -> 35;
         case 35 -> 4;
         case 36 -> 50;
         case 37 -> 59;
         case 38 -> 29;
         case 39 -> 26;
         case 40 -> 28;
         case 41 -> 21;
         case 42 -> 10;
         case 43 -> 41;
         case 44 -> 8;
         case 45 -> 16;
         case 46 -> 48;
         case 47 -> 51;
         case 48 -> 55;
         case 49 -> 14;
         case 50 -> 60;
         case 51 -> 13;
         case 52 -> 54;
         case 53 -> 1;
         case 54 -> 15;
         case 55 -> 11;
         case 56 -> 30;
         case 57 -> 37;
         case 58 -> 57;
         case 59 -> 63;
         case 60 -> 62;
         case 61 -> 5;
         case 62 -> 34;
         default -> 27;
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

      H[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      G[0] = "iHC_";
      G[1] = "\u0003y)~";
      G[2] = "\rU F";
      G[3] = "P\u0010Gz6d0";
      G[4] = "\u0014\u0015_\u0018Ka\u001f\u001aNW*o\u0014\u0011J\r";
      G[5] = "\u00149T\u0016P8F(_Q*L-`T\u0000\u0010bRdE\u001fW\u0007";
      G[6] = "wqXe^e$y]\u0007I\u000f4s\r9JhpeS\u0007^dt&Y`\u001ar*\u0018";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = G[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(H[var4], false, A5.class.getClassLoader());
            G[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = G[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = H[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            G[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  G[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(305401911103431L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = G[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = H[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            G[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(305401911103431L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  G[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(305401911103431L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 241 && var8 != 'S' && var8 != 'H') {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)G[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)G[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/A5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
