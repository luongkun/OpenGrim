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
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class jF {
   private static final z5 s;
   private final wX t;
   private F_ S;
   private He V;
   private boolean N;
   private Predicate<i9> B;
   private Predicate<iq> v;
   private final List<RH> R;
   private mK d;
   private static final long a = odd.Tj(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[28];
   private static final String[] e = new String[28];

   private jF(long var1, wX var3) {
      var1 = a ^ var1;
      super();
      this.S = a<"É">(6915312077818082110L, var1);
      this.V = a<"É">(6915753636515218398L, var1);
      this.N = (boolean)((int)b);
      this.B = a<"É">(6916091327945677971L, var1);
      this.v = var0 -> true;
      this.R = new ArrayList<>();
      this.t = var3;
   }

   public static jF i(wX var0) {
      long var1 = a ^ 134786457809238L;
      long var3 = var1 ^ 25497278639786L;
      return new jF(var3, var0);
   }

   public jF p(F_ var1) {
      long var2 = a ^ 99135337813290L;
      AY[] var4 = a<"Ç">(8856073846181698633L, var2);

      jF var10000;
      F_ var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 == null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw a<"Ç">(var5, 8855717182223539564L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = a<"É">(8855500584677185059L, var2);
      }

      var10000.S = var10001;
      return this;
   }

   public jF X(He var1) {
      long var2 = a ^ 27615943965662L;
      AY[] var4 = a<"Ç">(-7776772034333871427L, var2);

      jF var10000;
      He var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 == null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw a<"Ç">(var5, -7777275721464007784L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = a<"É">(-7777466890990467017L, var2);
      }

      var10000.V = var10001;
      return this;
   }

   public jF j(boolean var1) {
      this.N = var1;
      return this;
   }

   public jF t(Predicate<i9> var1) {
      long var2 = a ^ 14076926671038L;
      AY[] var4 = a<"Ç">(-7533591053737692707L, var2);

      jF var10000;
      Predicate var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 == null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw a<"Ç">(var5, -7534094192873623304L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = a<"É">(-7533497567509720038L, var2);
      }

      var10000.B = var10001;
      return this;
   }

   public jF J(Predicate<iq> var1) {
      long var2 = a ^ 139577824273889L;
      AY[] var4 = a<"Ç">(5344713814618385538L, var2);

      jF var10000;
      Predicate var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 == null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw a<"Ç">(var5, 5345481403448159655L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = var0 -> true;
      }

      var10000.v = var10001;
      return this;
   }

   public jF J(RH var1) {
      try {
         if (var1 != null) {
            this.R.add(var1);
         }

         return this;
      } catch (Pl var2) {
         throw a(var2);
      }
   }

   public jF C(mK var1) {
      this.d = var1;
      return this;
   }

   public boolean k() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jF.a J
      // 03: ldc2_w 40279632902141
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 91689380283399
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -2868680029927883106
      // 13: lload 1
      // 14: invokedynamic Ç (JJ)[La/AY; bsm=a/jF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: getstatic a/jF.s La/z5;
      // 1e: aload 0
      // 1f: getfield a/jF.t La/wX;
      // 22: aload 0
      // 23: getfield a/jF.S La/F_;
      // 26: aload 0
      // 27: getfield a/jF.V La/He;
      // 2a: aload 0
      // 2b: getfield a/jF.N Z
      // 2e: aload 0
      // 2f: getfield a/jF.B Ljava/util/function/Predicate;
      // 32: aload 0
      // 33: getfield a/jF.v Ljava/util/function/Predicate;
      // 36: aload 0
      // 37: getfield a/jF.R Ljava/util/List;
      // 3a: lload 3
      // 3b: dup2_x1
      // 3c: pop2
      // 3d: aload 0
      // 3e: getfield a/jF.d La/mK;
      // 41: bipush 9
      // 43: anewarray 4
      // 46: dup_x1
      // 47: swap
      // 48: bipush 8
      // 4a: swap
      // 4b: aastore
      // 4c: dup_x1
      // 4d: swap
      // 4e: bipush 7
      // 50: swap
      // 51: aastore
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58: bipush 6
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x1
      // 5d: swap
      // 5e: bipush 5
      // 5f: swap
      // 60: aastore
      // 61: dup_x1
      // 62: swap
      // 63: bipush 4
      // 64: swap
      // 65: aastore
      // 66: dup_x1
      // 67: swap
      // 68: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6b: bipush 3
      // 6c: swap
      // 6d: aastore
      // 6e: dup_x1
      // 6f: swap
      // 70: bipush 2
      // 71: swap
      // 72: aastore
      // 73: dup_x1
      // 74: swap
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 0
      // 7b: swap
      // 7c: aastore
      // 7d: ldc2_w -2868764926936443437
      // 80: lload 1
      // 81: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mK; bsm=a/jF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ifnull 97
      // 89: bipush 1
      // 8a: goto 98
      // 8d: ldc2_w -2868039451854209093
      // 90: lload 1
      // 91: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/jF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: bipush 0
      // 98: aload 5
      // 9a: ifnonnull ce
      // 9d: ldc2_w -2867989061094470238
      // a0: lload 1
      // a1: invokedynamic Ç (JJ)Z bsm=a/jF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ifeq c4
      // a9: goto b6
      // ac: ldc2_w -2868039451854209093
      // af: lload 1
      // b0: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/jF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: bipush 0
      // b7: goto c5
      // ba: ldc2_w -2868039451854209093
      // bd: lload 1
      // be: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/jF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: athrow
      // c4: bipush 1
      // c5: ldc2_w -2867894036757419335
      // c8: lload 1
      // c9: invokedynamic Ç (ZJJ)V bsm=a/jF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: ireturn
      // try (14 -> 90): 90 a/Pl
      // try (95 -> 101): 102 a/Pl
      // try (97 -> 108): 108 a/Pl
   }

   public mK k() {
      long var1 = a ^ 102638127333035L;
      long var3 = var1 ^ 46862402473297L;
      AY[] var5 = a<"Ç">(-7969648074311108664L, var1);

      try {
         z5 var10000 = s;
         wX var10001 = this.t;
         F_ var10002 = this.S;
         He var10003 = this.V;
         boolean var10004 = this.N;
         List var10008 = this.R;
         mK var10009 = this.d;
         Object[] var10011 = new Object[]{null, null, null, null, this.B, this.v, var3, var10008, var10009};
         var10011[3] = var10004;
         var10011[2] = var10003;
         var10011[1] = var10002;
         var10011[0] = var10001;
         mK var7 = a<"á">(var10000, var10011, -7969576368219235195L, var1);
         if (a<"Ç">(-7969535884677452985L, var1)) {
            a<"Ç">(new AY[3], -7969709301868667596L, var1);
         }

         return var7;
      } catch (Pl var6) {
         throw a<"Ç">(var6, -7970011607515842835L, var1);
      }
   }

   public lz n() {
      long var1 = a ^ 61850904614919L;
      long var3 = var1 ^ 41232112597942L;
      return a<"á">(s, new Object[]{this.t, this.v, var3}, -591821894932540468L, var1);
   }

   static {
      a();
      long var0 = a ^ 20419929081003L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -716144778997412359L;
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
      s = new z5();
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 28;
         case 1 -> 14;
         case 2 -> 58;
         case 3 -> 29;
         case 4 -> 38;
         case 5 -> 59;
         case 6 -> 10;
         case 7 -> 27;
         case 8 -> 31;
         case 9 -> 57;
         case 10 -> 47;
         case 11 -> 40;
         case 12 -> 52;
         case 13 -> 45;
         case 14 -> 54;
         case 15 -> 50;
         case 16 -> 35;
         case 17 -> 3;
         case 18 -> 56;
         case 19 -> 0;
         case 20 -> 2;
         case 21 -> 7;
         case 22 -> 20;
         case 23 -> 62;
         case 24 -> 9;
         case 25 -> 24;
         case 26 -> 60;
         case 27 -> 55;
         case 28 -> 61;
         case 29 -> 23;
         case 30 -> 12;
         case 31 -> 41;
         case 32 -> 51;
         case 33 -> 6;
         case 34 -> 33;
         case 35 -> 19;
         case 36 -> 48;
         case 37 -> 30;
         case 38 -> 34;
         case 39 -> 1;
         case 40 -> 13;
         case 41 -> 32;
         case 42 -> 17;
         case 43 -> 11;
         case 44 -> 49;
         case 45 -> 42;
         case 46 -> 36;
         case 47 -> 16;
         case 48 -> 53;
         case 49 -> 25;
         case 50 -> 21;
         case 51 -> 15;
         case 52 -> 18;
         case 53 -> 37;
         case 54 -> 4;
         case 55 -> 63;
         case 56 -> 44;
         case 57 -> 43;
         case 58 -> 26;
         case 59 -> 22;
         case 60 -> 39;
         case 61 -> 8;
         case 62 -> 5;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "om\u0011f";
      c[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      c[2] = void.class;
      e[2] = "java/lang/Void";
      c[3] = "*$`~";
      c[4] = "y5i18\"\f\u0015b>)mm\u001bi5-7\u0019";
      c[5] = ".\u000b_W";
      c[6] = "&vhJ";
      c[7] = "Tykh";
      c[8] = "\u0007#\u00127";
      c[9] = "4\u0004\n\u0017\u001b\u0002T";
      c[10] = "BkBr";
      c[11] = "7Nr]";
      c[12] = "Qk'xL_Oc=7\u0004_Ui%p\rD\u0015Z#|\u0006CXk%|";
      c[13] = ".m5:[][M>5J\u0012:C5>NHN";
      c[14] = "GP_A";
      c[15] = "\u001ea\u001dS\t\u0013~";
      c[16] = "\u001a\"W@o\\\u0011-F\u000f\u000eR\u001a&BU";
      c[17] = "281\u0004-d5>6\u0000\u0014_\r8hX.4d?n_*";
      c[18] = "ct\u0011\u0003wcov@ULc_,\u0010\u0005v3op\u0019Bu\nb{D\u0001u:>r\u0003\u0002L";
      c[19] = "LYMy\u001e#\u001d\u001e\u001f\u000bf\u0018\\\u001a\u0017bVh\u0010_\u0004\u000b";
      c[20] = "\"0_2\bhsw\r@AS2s\u0005)@#~6\u0016@\u00003wc\u0007pB21uf";
      c[21] = "\b&WR<1\fp\u001aS\u0003-2{UHn;W2[CrK[p\u0003Kjp\u000e%\u0014S\u0003";
      c[22] = "60r1adk/|?\u001f!\u000b+g`}%n0v {[2\"&6~kp#` \u001f";
      c[23] = "itBn\r\u0000;r\u0015pq V0P\u007f\t\u0017=bV(\u0017";
      c[24] = "o5\u00038&)kcN9\u0019<Uh\u0001\"t#0!\u000f)hSn#E)rjm&S)\u0019";
      c[25] = "3SLbC'nLBl=S\u000eHY3_fkSHsY\u0018";
      c[26] = "*\\FAR<.\n\u000b@m;\u0010\u0001C\u0013\r9u@\u0004V]";
      c[27] = "Ky(G\u007fJ\u001a>z5.q[:r\\7\u0001\u0017\u007fa5";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, jF.class.getClassLoader());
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
            var12 = b(1156500834411962L, 0L);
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
            var23 = b(1156500834411962L, 0L);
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
            var23 = b(1156500834411962L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 254 && var8 != 201 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("a/jF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
