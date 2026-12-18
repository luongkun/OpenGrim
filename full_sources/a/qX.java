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
import org.jspecify.annotations.Nullable;

public class qX extends OB {
   public final MW<@Nullable Bt> X2;
   public final M8 XT;
   private final Sj XB;
   private static final long ab = odd.WL(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[34];
   private static final String[] db = new String[34];

   public qX() {
      long var1 = ab ^ 121672837698749L;
      super();
      this.X2 = new MW<>(this, null, b<"À">(6263727027982534778L, var1));
      this.XT = new M8(this, false, b<"À">(6263727027982534778L, var1));
      this.XB = new Sj();
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 37858843410508L;
      b<"w">(this, var1, var3, -9074288142230141111L, var5);
   }

   @Override
   protected int W() {
      return 0;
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
      // 000: getstatic a/qX.ab J
      // 003: ldc2_w 7249088734125
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6776923804629659679
      // 00b: lload 2
      // 00c: invokedynamic ò (JJ)[I bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qX.X2 La/MW;
      // 015: ldc2_w -6777230298848402968
      // 018: lload 2
      // 019: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: checkcast a/Bt
      // 021: astore 5
      // 023: astore 4
      // 025: aload 5
      // 027: ifnull 0b5
      // 02a: aload 0
      // 02b: aload 4
      // 02d: ifnull 066
      // 030: goto 03d
      // 033: ldc2_w -6777169547292374760
      // 036: lload 2
      // 037: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: ldc2_w -6777326528393321638
      // 040: lload 2
      // 041: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: fconst_0
      // 047: fcmpg
      // 048: ifle 0b5
      // 04b: goto 058
      // 04e: ldc2_w -6777169547292374760
      // 051: lload 2
      // 052: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 0
      // 059: goto 066
      // 05c: ldc2_w -6777169547292374760
      // 05f: lload 2
      // 060: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: getfield a/qX.XT La/M8;
      // 069: aload 4
      // 06b: ifnull 0fd
      // 06e: ldc2_w -6774203715073601732
      // 071: lload 2
      // 072: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ifne 0c0
      // 07a: goto 087
      // 07d: ldc2_w -6777169547292374760
      // 080: lload 2
      // 081: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 0
      // 088: aload 4
      // 08a: ifnull 0e8
      // 08d: goto 09a
      // 090: ldc2_w -6777169547292374760
      // 093: lload 2
      // 094: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: ldc2_w -6776831249392254503
      // 09d: lload 2
      // 09e: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: fconst_0
      // 0a4: fcmpg
      // 0a5: ifgt 0c0
      // 0a8: goto 0b5
      // 0ab: ldc2_w -6777169547292374760
      // 0ae: lload 2
      // 0af: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: return
      // 0b6: ldc2_w -6777169547292374760
      // 0b9: lload 2
      // 0ba: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 1
      // 0c1: ldc2_w -6776950974496809277
      // 0c4: lload 2
      // 0c5: invokedynamic w (Ljava/lang/Object;JJ)V bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 1
      // 0cb: aload 0
      // 0cc: ldc2_w -6777007246427700626
      // 0cf: lload 2
      // 0d0: invokedynamic w (Ljava/lang/Object;JJ)La/EJ; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w -6777138013374735372
      // 0d8: lload 2
      // 0d9: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w -6777572877472658712
      // 0e1: lload 2
      // 0e2: invokedynamic w (Ljava/lang/Object;FJJ)V bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 0
      // 0e8: aload 4
      // 0ea: ifnull 121
      // 0ed: getfield a/qX.XT La/M8;
      // 0f0: goto 0fd
      // 0f3: ldc2_w -6777169547292374760
      // 0f6: lload 2
      // 0f7: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: ldc2_w -6774203715073601732
      // 100: lload 2
      // 101: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ifeq 120
      // 109: aload 0
      // 10a: ldc2_w -6777326528393321638
      // 10d: lload 2
      // 10e: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: goto 12a
      // 116: ldc2_w -6777169547292374760
      // 119: lload 2
      // 11a: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aload 0
      // 121: ldc2_w -6776831249392254503
      // 124: lload 2
      // 125: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: fstore 6
      // 12c: aload 1
      // 12d: aload 0
      // 12e: getfield a/qX.XB La/Sj;
      // 131: aload 5
      // 133: ldc2_w -6777909434556273988
      // 136: lload 2
      // 137: invokedynamic w (Ljava/lang/Object;JJ)La/yR; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w -6777381490507594069
      // 13f: lload 2
      // 140: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Sj; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: fconst_0
      // 146: aload 0
      // 147: ldc2_w -6776831249392254503
      // 14a: lload 2
      // 14b: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: fload 6
      // 152: fsub
      // 153: fconst_2
      // 154: fdiv
      // 155: aload 0
      // 156: ldc2_w -6777326528393321638
      // 159: lload 2
      // 15a: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: fload 6
      // 161: aload 0
      // 162: ldc2_w -6777007246427700626
      // 165: lload 2
      // 166: invokedynamic w (Ljava/lang/Object;JJ)La/EJ; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w -6777827225658667545
      // 16e: lload 2
      // 16f: invokedynamic w (Ljava/lang/Object;JJ)La/G4; bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ldc2_w -6777660853685060748
      // 177: lload 2
      // 178: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: aload 1
      // 17e: ldc2_w -6777453546818377135
      // 181: lload 2
      // 182: invokedynamic w (Ljava/lang/Object;JJ)V bsm=a/qX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: return
      // try (15 -> 20): 21 a/Pl
      // try (17 -> 31): 32 a/Pl
      // try (25 -> 37): 38 a/Pl
      // try (42 -> 49): 50 a/Pl
      // try (45 -> 57): 58 a/Pl
      // try (54 -> 68): 69 a/Pl
      // try (62 -> 74): 74 a/Pl
      // try (94 -> 97): 98 a/Pl
      // try (102 -> 111): 111 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 3;
         case 2 -> 25;
         case 3 -> 56;
         case 4 -> 9;
         case 5 -> 62;
         case 6 -> 54;
         case 7 -> 41;
         case 8 -> 60;
         case 9 -> 15;
         case 10 -> 47;
         case 11 -> 20;
         case 12 -> 31;
         case 13 -> 51;
         case 14 -> 46;
         case 15 -> 22;
         case 16 -> 38;
         case 17 -> 18;
         case 18 -> 34;
         case 19 -> 4;
         case 20 -> 24;
         case 21 -> 63;
         case 22 -> 57;
         case 23 -> 8;
         case 24 -> 10;
         case 25 -> 50;
         case 26 -> 61;
         case 27 -> 33;
         case 28 -> 6;
         case 29 -> 36;
         case 30 -> 42;
         case 31 -> 37;
         case 32 -> 39;
         case 33 -> 55;
         case 34 -> 40;
         case 35 -> 11;
         case 36 -> 43;
         case 37 -> 59;
         case 38 -> 0;
         case 39 -> 16;
         case 40 -> 30;
         case 41 -> 53;
         case 42 -> 29;
         case 43 -> 27;
         case 44 -> 12;
         case 45 -> 28;
         case 46 -> 26;
         case 47 -> 49;
         case 48 -> 1;
         case 49 -> 35;
         case 50 -> 21;
         case 51 -> 17;
         case 52 -> 7;
         case 53 -> 32;
         case 54 -> 2;
         case 55 -> 14;
         case 56 -> 45;
         case 57 -> 44;
         case 58 -> 52;
         case 59 -> 13;
         case 60 -> 48;
         case 61 -> 19;
         case 62 -> 23;
         default -> 5;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "4]oE";
      bb[1] = float.class;
      db[1] = "java/lang/Float";
      bb[2] = void.class;
      db[2] = "java/lang/Void";
      bb[3] = "KN\u000e\u0018";
      bb[4] = ":'\u001f\u0017";
      bb[5] = "&%\u001b/";
      bb[6] = "ti\u001b]";
      bb[7] = "\u0005\u0000\u0014\u000b";
      bb[8] = "u1IP";
      bb[9] = "uF\u0004h";
      bb[10] = "\u0000\u0002";
      bb[11] = "\tp\u00198";
      bb[12] = "&C\u007ft\u0000|-Ln;ar&Gja";
      bb[13] = "ke\u0016G";
      bb[14] = "3Y/\u0010";
      bb[15] = boolean.class;
      db[15] = "java/lang/Boolean";
      bb[16] = "p:\u0000{";
      bb[17] = ".;\u0016\"\u0002\u001d'/PF_ss\u007f\u0015;_\u0016 >I-<J*.P9N\u0011v7\u001bF";
      bb[18] = "Y]l\u0002zI\u001e\ngG\u001bbc\u000biEgU\u0005\u0000{\u0015a+Y]l\u0002zI\u001e\ngG\u001b";
      bb[19] = "94F%Ab0 \u0000A\u0007\fd*\u0010:\u0000~?v\tq\u007f";
      bb[20] = "~\ta$j2)Vv~\u0014&EPfwu.5\u001ehxz^";
      bb[21] = "I\u001cqRDP\u0006\u0011,YzpHp)UEQ\n\u0016\"G\u0015Wt";
      bb[22] = "\u000f^\u0007-\u0003g\u0006JAIy\tU\u0019\u00044\u00038\f\u001c\u000bt=0Q\u001eG*Xc\u0010BQI\u00043U]Y,Wr\tK:p\u00077\u0016C_#Fk\u0000 \u0003s\u0003t\bEP2_bk\u001cW'\\y\u001bRY(S\tR@Q2B{\t\u001cHy=";
      bb[23] = "1fok5^opf{Rd\u000f#;%/Fjpzy9%6 ?f1@eacpR\u001coqzd G3h1\u001b";
      bb[24] = "\u0002\u00139^ck\u000b\u0007\u007f:\u0007\u0005_\roA\"w\u0004Qv\n]";
      bb[25] = "&=I?J\nx+@/-*\u0018zB%\u0010\u000ft-\u001d2Jq";
      bb[26] = "!RX\u0016L|\u007fDQ\u0006+|\u001f\u0017\fXVdzDM\u0004@\u0007";
      bb[27] = "\u0019~>\u0017 k^)5RA[#,0\u0002'cA)2\u0014p\t";
      bb[28] = "+mx\u001d*\u0013m+nQN\u0002\u0014 cR(\u0017(}sM/k";
      bb[29] = "\u001e<u8'\u0001@*|(@\" y!v=\u0019E*`*+z";
      bb[30] = "\u000bELu.\u0001\\\u001a[/P\u00170\u0019\u001cv-\u000eUJ]*;m";
      bb[31] = "zW.\b \u0018$A'\u0018G\nD\u001a+\n ^x\u0014:\u0011}cu@2\u001fz_{Q)BG";
      bb[32] = "\u0000@Q(p\u0019Q\u001f\u000f?\t+j\u0016Uwn\u0012\u0018G\n)y";
      bb[33] = "4f|)RP4dw/?v]dx2NZl5x>\u0002+";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, qX.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(913777980269094L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(913777980269094L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(913777980269094L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 218 && var8 != 233 && var8 != 192 && var8 != 'Q') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
