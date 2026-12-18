package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public abstract class C0k {
   private final ti q;
   private final List<_A<?>> C;
   private final @Nullable _A<?> l;
   private static final long a = odd.XT(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[34];
   private static final String[] c = new String[34];

   protected C0k(ti var1, List<_A<?>> var2) {
      long var3 = a ^ 87192911412494L;
      long var5 = var3 ^ 16761146890976L;
      super();
      a<"ô">(-4282580351995640740L, var3);
      this.q = Objects.requireNonNull(var1, null);

      C0k var10000;
      _A var10001;
      label25: {
         try {
            this.C = List.copyOf(var2);
            var10000 = this;
            if (a<"é">(a<"é">(var1, -4282168486999651018L, var3), -4281815230118311168L, var3) == a<"õ">(-4278589376852632811L, var3)) {
               var10001 = a<"é">(
                  this, new Object[]{a<"é">(a<"é">(var1, -4282168486999651018L, var3), -4282711432476201871L, var3), var5}, -4282027263057123192L, var3
               );
               break label25;
            }
         } catch (IllegalStateException var9) {
            throw a<"ô">(var9, -4282357361329496940L, var3);
         }

         var10001 = null;
      }

      try {
         var10000.l = var10001;
         if (a<"ô">(-4282085859300439547L, var3)) {
            a<"ô">(new AY[3], -4282720175382333181L, var3);
         }
      } catch (IllegalStateException var8) {
         throw a<"ô">(var8, -4282357361329496940L, var3);
      }
   }

   public ti h() {
      return this.q;
   }

   public List<_A<?>> n() {
      return this.C;
   }

   public _A<?> J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0k.a J
      // 03: ldc2_w 70369864210923
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6950242321593737401
      // 0b: lload 1
      // 0c: invokedynamic ô (JJ)[La/AY; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 5d
      // 17: getfield a/C0k.l La/_A;
      // 1a: ifnonnull 5c
      // 1d: goto 2a
      // 20: ldc2_w 6951039832855263345
      // 23: lload 1
      // 24: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new java/lang/IllegalStateException
      // 2d: dup
      // 2e: aload 0
      // 2f: getfield a/C0k.q La/ti;
      // 32: ldc2_w 6950383411150501920
      // 35: lload 1
      // 36: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 0
      // 3c: getfield a/C0k.q La/ti;
      // 3f: ldc2_w 6951201844446308819
      // 42: lload 1
      // 43: invokedynamic é (Ljava/lang/Object;JJ)La/lR; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 4b: pop
      // 4c: pop
      // 4d: aconst_null
      // 4e: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 51: athrow
      // 52: ldc2_w 6951039832855263345
      // 55: lload 1
      // 56: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: getfield a/C0k.l La/_A;
      // 60: areturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 36): 36 java/lang/IllegalStateException
   }

   public boolean S(DA var1) {
      long var2 = a ^ 935950861830L;
      long var4 = var2 ^ 25172842623720L;
      throw a<"é">(this, new Object[]{var4, a<"õ">(-28162100427903328L, var2)}, -29235266590960711L, var2);
   }

   public int r(DA var1) {
      long var2 = a ^ 86929243436708L;
      long var4 = var2 ^ 98076182151754L;
      throw a<"é">(this, new Object[]{var4, a<"õ">(-3514434802980231966L, var2)}, -3514376196269366501L, var2);
   }

   public float q(DA var1) {
      long var2 = a ^ 38780470080466L;
      long var4 = var2 ^ 58796516296508L;
      throw a<"é">(this, new Object[]{var4, a<"õ">(-8480912835480250767L, var2)}, -8481402681086253459L, var2);
   }

   public CharSequence B(DA var1) {
      long var2 = a ^ 102272032527555L;
      long var4 = var2 ^ 82708075651117L;
      throw a<"é">(this, new Object[]{var4, a<"õ">(7880839474859262336L, var2)}, 7880595058972492156L, var2);
   }

   public @Nullable Object L(DA var1) {
      long var2 = a ^ 133092227906392L;
      long var4 = var2 ^ 122282477621174L;
      throw a<"é">(this, new Object[]{var4, a<"õ">(4812469931251981635L, var2)}, 4811633840397037287L, var2);
   }

   private _A f(Object @Nullable [] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0k.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 2875642008683833125
      // 15: lload 2
      // 16: invokedynamic ô (JJ)[La/AY; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/C0k.C Ljava/util/List;
      // 1f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 24: astore 6
      // 26: astore 5
      // 28: aload 6
      // 2a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2f: ifeq 82
      // 32: aload 6
      // 34: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 39: checkcast a/_A
      // 3c: astore 7
      // 3e: aload 7
      // 40: aload 5
      // 42: ifnull 7c
      // 45: ldc2_w 2876398257275437748
      // 48: lload 2
      // 49: invokedynamic é (Ljava/lang/Object;JJ)La/QR; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ldc2_w 2875555151991823285
      // 51: lload 2
      // 52: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 1
      // 58: bipush 0
      // 59: aaload
      // 5a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 5d: ifeq 7d
      // 60: goto 6d
      // 63: ldc2_w 2876498738973310957
      // 66: lload 2
      // 67: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 7
      // 6f: goto 7c
      // 72: ldc2_w 2876498738973310957
      // 75: lload 2
      // 76: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: areturn
      // 7d: aload 5
      // 7f: ifnonnull 28
      // 82: new java/lang/IllegalArgumentException
      // 85: dup
      // 86: aload 0
      // 87: getfield a/C0k.q La/ti;
      // 8a: ldc2_w 2875782943657557948
      // 8d: lload 2
      // 8e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/C0k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: aconst_null
      // 94: pop
      // 95: pop
      // 96: aconst_null
      // 97: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 9a: lload 2
      // 9b: lconst_0
      // 9c: lcmp
      // 9d: iflt 39
      // a0: athrow
      // try (27 -> 41): 42 java/lang/IllegalStateException
      // try (30 -> 47): 48 java/lang/IllegalStateException
   }

   private IllegalStateException Z(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      a<"é">(this.q, 8424127235693259964L, var2);
      String.valueOf(a<"é">(this.q, 8424997721845742927L, var2));
      a<"é">((f9)var1[1], 8423471175845936626L, var2);
      return new IllegalStateException((String)null);
   }

   static {
      a();
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 18;
         case 2 -> 17;
         case 3 -> 27;
         case 4 -> 5;
         case 5 -> 21;
         case 6 -> 25;
         case 7 -> 28;
         case 8 -> 46;
         case 9 -> 3;
         case 10 -> 31;
         case 11 -> 29;
         case 12 -> 50;
         case 13 -> 13;
         case 14 -> 34;
         case 15 -> 14;
         case 16 -> 24;
         case 17 -> 6;
         case 18 -> 9;
         case 19 -> 8;
         case 20 -> 23;
         case 21 -> 36;
         case 22 -> 62;
         case 23 -> 35;
         case 24 -> 33;
         case 25 -> 44;
         case 26 -> 45;
         case 27 -> 0;
         case 28 -> 42;
         case 29 -> 15;
         case 30 -> 2;
         case 31 -> 60;
         case 32 -> 63;
         case 33 -> 57;
         case 34 -> 41;
         case 35 -> 20;
         case 36 -> 48;
         case 37 -> 43;
         case 38 -> 16;
         case 39 -> 4;
         case 40 -> 22;
         case 41 -> 59;
         case 42 -> 30;
         case 43 -> 49;
         case 44 -> 52;
         case 45 -> 12;
         case 46 -> 61;
         case 47 -> 32;
         case 48 -> 19;
         case 49 -> 51;
         case 50 -> 39;
         case 51 -> 37;
         case 52 -> 26;
         case 53 -> 1;
         case 54 -> 56;
         case 55 -> 11;
         case 56 -> 10;
         case 57 -> 55;
         case 58 -> 7;
         case 59 -> 53;
         case 60 -> 40;
         case 61 -> 47;
         case 62 -> 58;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u001c\u001d5bL";
      b[1] = "Q]n'dt$}e(u;Esn#qa1";
      b[2] = "n\u007fu0";
      b[3] = ">u\u0012\u0012";
      b[4] = "lv_(";
      b[5] = "B$O\u000fo|I+^@\b|D ^\u000f-C\\$M\u000b\u0004hK I\u001a(\u007fF";
      b[6] = "j\u007f\u001dO";
      b[7] = "fe;+";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = "Q9?R\fl1";
      b[10] = "\u0018m\u0018)\u0012{x";
      b[11] = void.class;
      c[11] = "java/lang/Void";
      b[12] = "a=nSq-j2\u007f\u001c\f5y5vU";
      b[13] = "t\u0018T/82\u00018_ )}`6T+-'\u0014";
      b[14] = "\u000b\u007fwZ";
      b[15] = "cK\u0010(uihD\u0001g\u0014gcO\u0005=";
      b[16] = "GUI\"GlI\u001aJH[\fH[Fv^u\u001f\u0007P555\t\tV%V7\u001e\u001eCH";
      b[17] = "\u001dE_'.#X\u0013\u000e3Q\u000f&\u0013\f|4-WVZ- ";
      b[18] = "Ba\u0002\u0000iB\u00077S\u0014\u0016Jy7Q[sL\br\u0007\ng";
      b[19] = "00I[\u0015Br5\u0001^r8H^KRL\u001fu/\u000e\u0004\u001d\u000b\n";
      b[20] = "ap\n\u001fx=o?\tuc]c|\u0003\u0017x!;p\u001b\u001a\nab+\u000b\u0007v9n3\u0006u";
      b[21] = ":b-p!?8u:eL\u0016\u0003{)|}`m\u007f,=.\\";
      b[22] = ">2\"\u0017\u0013<22z\u0010wOR_$\u001bNaegf\u001e\u0006d\u0002";
      b[23] = "\u001e-nC\b3_/b\u0018m2#)0\u0003]6Ftc\u0001\u0006R";
      b[24] = "'\t\u000b(\t]%\u001e\u001c=dd\u001eF\u0004e\u001eW&A\u0017)[>";
      b[25] = "$\u000f3zF3 \nr)z\u001b\u001ffs)\u001b:5\u0018{-\u00198M";
      b[26] = "N\u001e\u0004\u000ei\u0016B\u001e\\\t\rm7s\b\u000elH\n\r\u0000\nnJr";
      b[27] = "l\u0014p\u001bgk)B!\u000f\u0018uWB#@}e&\u0007u\u0011i";
      b[28] = "wMT2I?2\u001b\u0005&6\rL\u001b\u0007iS1=^Q8G";
      b[29] = "YY\u001aW*vW\u0016\u0019=\n\u0016VW\u0015\u00033o\u0001\u000b\u0003@X*Z\u0002\u001bO$rV\u001a\u0016=";
      b[30] = "\u0007C0d\u000eo\u0005T'qct>\f?)\u0019e\u0006\u000b,e\\\f\u0001U )\u001ckLL;jc";
      b[31] = "\be;x(lJ`s}O\nl\u000b2~.3Ju:z,12";
      b[32] = "Zw>%\u0007\u0003\u001f!o1x\u0014a*b!\u001f\n\u001f\"f#\u001dr";
      b[33] = "m(15N\u0005(~`!1>V~bnT\u000b';4?@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, C0k.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1056509865178904L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1056509865178904L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1056509865178904L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 'K' && var8 != 245 && var8 != 'l') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/C0k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
