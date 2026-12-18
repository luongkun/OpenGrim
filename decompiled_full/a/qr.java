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

public class qr extends OB {
   public final MW<S4> Go;
   public final Mk GI;
   private final Wu Gm;
   private static final long ab = odd.xM(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[33];
   private static final String[] db = new String[33];

   public qr() {
      long var1 = ab ^ 49428702929574L;
      super();
      b<"p">(284805171437534946L, var1);
      this.Go = new MW<>(this, b<"À">(284685587830345921L, var1), b<"À">(284571781483392130L, var1));
      this.GI = new Mk(this, 2.0F, b<"À">(287785045137587303L, var1));

      try {
         this.Gm = new Wu(this);
         if (!b<"p">(283783087611441336L, var1)) {
            b<"p">(new int[3], 283962459826402365L, var1);
         }
      } catch (Pl var4) {
         throw b<"p">(var4, 284179497855529462L, var1);
      }
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 53247559148356L;
      S4 var7 = (S4)b<"m">(this.Go, -9074006645108584032L, var5);
      b<"m">(
         this,
         Math.clamp(b<"m">(var7, -9073694960076746101L, var5), var1, var2),
         Math.clamp(b<"m">(var7, -9074589603108247291L, var5), var3, var4),
         -9074499839022475390L,
         var5
      );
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
      // 00: getstatic a/qr.ab J
      // 03: ldc2_w 22629451497637
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6777657219177063199
      // 0b: lload 2
      // 0c: invokedynamic p (JJ)[I bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnull 54
      // 19: getfield a/qr.Go La/MW;
      // 1c: ldc2_w -6776927942322228671
      // 1f: lload 2
      // 20: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: checkcast a/S4
      // 28: ldc2_w -6777595681001735490
      // 2b: lload 2
      // 2c: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: invokeinterface java/util/List.isEmpty ()Z 1
      // 36: ifne ca
      // 39: goto 46
      // 3c: ldc2_w -6777174310159379467
      // 3f: lload 2
      // 40: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: goto 54
      // 4a: ldc2_w -6777174310159379467
      // 4d: lload 2
      // 4e: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: ldc2_w -6776966221426678311
      // 57: lload 2
      // 58: invokedynamic m (Ljava/lang/Object;JJ)F bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: fconst_0
      // 5e: aload 4
      // 60: ifnull 8c
      // 63: fcmpl
      // 64: ifle ca
      // 67: goto 74
      // 6a: ldc2_w -6777174310159379467
      // 6d: lload 2
      // 6e: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 0
      // 75: ldc2_w -6777353302793729456
      // 78: lload 2
      // 79: invokedynamic m (Ljava/lang/Object;JJ)F bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: fconst_0
      // 7f: goto 8c
      // 82: ldc2_w -6777174310159379467
      // 85: lload 2
      // 86: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: fcmpl
      // 8d: ifle ca
      // 90: aload 1
      // 91: aload 0
      // 92: getfield a/qr.Gm La/Wu;
      // 95: fconst_0
      // 96: fconst_0
      // 97: aload 0
      // 98: ldc2_w -6776966221426678311
      // 9b: lload 2
      // 9c: invokedynamic m (Ljava/lang/Object;JJ)F bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: aload 0
      // a2: ldc2_w -6777353302793729456
      // a5: lload 2
      // a6: invokedynamic m (Ljava/lang/Object;JJ)F bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: ldc2_w -6777247829788604576
      // ae: lload 2
      // af: invokedynamic À (JJ)La/G4; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ldc2_w -6777741141533176439
      // b7: lload 2
      // b8: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: goto ca
      // c0: ldc2_w -6777174310159379467
      // c3: lload 2
      // c4: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/qr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: return
      // try (8 -> 21): 22 a/Pl
      // try (11 -> 27): 28 a/Pl
      // try (32 -> 40): 41 a/Pl
      // try (38 -> 50): 51 a/Pl
      // try (55 -> 76): 77 a/Pl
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
         case 0 -> 4;
         case 1 -> 12;
         case 2 -> 16;
         case 3 -> 37;
         case 4 -> 7;
         case 5 -> 63;
         case 6 -> 60;
         case 7 -> 55;
         case 8 -> 18;
         case 9 -> 43;
         case 10 -> 36;
         case 11 -> 52;
         case 12 -> 17;
         case 13 -> 46;
         case 14 -> 3;
         case 15 -> 45;
         case 16 -> 47;
         case 17 -> 54;
         case 18 -> 61;
         case 19 -> 29;
         case 20 -> 25;
         case 21 -> 11;
         case 22 -> 44;
         case 23 -> 56;
         case 24 -> 39;
         case 25 -> 5;
         case 26 -> 62;
         case 27 -> 30;
         case 28 -> 1;
         case 29 -> 57;
         case 30 -> 27;
         case 31 -> 0;
         case 32 -> 58;
         case 33 -> 9;
         case 34 -> 53;
         case 35 -> 26;
         case 36 -> 41;
         case 37 -> 32;
         case 38 -> 22;
         case 39 -> 31;
         case 40 -> 15;
         case 41 -> 59;
         case 42 -> 33;
         case 43 -> 49;
         case 44 -> 34;
         case 45 -> 10;
         case 46 -> 8;
         case 47 -> 6;
         case 48 -> 48;
         case 49 -> 14;
         case 50 -> 28;
         case 51 -> 20;
         case 52 -> 38;
         case 53 -> 35;
         case 54 -> 13;
         case 55 -> 21;
         case 56 -> 23;
         case 57 -> 19;
         case 58 -> 51;
         case 59 -> 50;
         case 60 -> 2;
         case 61 -> 40;
         case 62 -> 42;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "UyR\\";
      bb[1] = float.class;
      db[1] = "java/lang/Float";
      bb[2] = void.class;
      db[2] = "java/lang/Void";
      bb[3] = "\u0011&!\u0005";
      bb[4] = "r\fYx";
      bb[5] = "/W\b[\u001f}$X\u0019\u0014~s/S\u001dN";
      bb[6] = "t) v\t\u0015j!:9k\tm<";
      bb[7] = "\u0011vEF";
      bb[8] = "?4";
      bb[9] = "]\u0004aq";
      bb[10] = "\fnjK";
      bb[11] = "_8F\u0013";
      bb[12] = "\u0007zF,";
      bb[13] = "kBE;";
      bb[14] = "\u0007t`n";
      bb[15] = boolean.class;
      db[15] = "java/lang/Boolean";
      bb[16] = "\f*";
      bb[17] = "c.hZN73\"wZ#!\"B(\u0005\u001aq:!i\\\u001a4Y";
      bb[18] = "E1}5<\u001a\u001d'\u007fG@|G|t(;\u001bA!(v\u0001EB$\u007f}fC\u001fx!G8\u0003\u0019{}(n\u0018\u001e<\u0010";
      bb[19] = "/\u0019\u0019jC\u0016\u007f\u0015\u0006j.\u0015^u\\lJ\u0006/\u0012Z1\u0016X\u0015";
      bb[20] = "\u00012CtqRQ>\\t\u001cL;dS2&@D4_-&";
      bb[21] = ".0;z\u0010F$2!k)R\u001fl6bQ\u0006ff4x@";
      bb[22] = "\n@%\u0013-FDZ7\u0011S\u00046WkQ(\u0013XZgV-}";
      bb[23] = "*\u0007T`F1*\u0003\u0003t:,\u0014]\u000f=\u0005,%\u000bS5H^-^\u000eb\u00009+\u0003R<:g(\u0006\u00057]auZ[\r\u0003bp\rPj\u0005?,Sj4\u0006:{X\r2[f%bZ4W1-\u0005\u00103Ff\u0014[\u0015j\u00013{\r\u000emF^";
      bb[24] = "V\u001f6\u00174K\u000e\t4eQ-TR?\n3JR\u000fcT\t";
      bb[25] = "f\u0011\"n=Is\u0013,kCr\u000f\u00137 |\u000bwB+rs;";
      bb[26] = "DRs\u0006&\u001f\nHa\u0004XxxE=D#J\u0016H1C&$APf@5K\u0017Ka\u0007X";
      bb[27] = "\u0006\u0006\u0007qD\u0007\u0002D\u0010:-S<A\u0002jLZL\u001aEh\u001d:";
      bb[28] = "YF%\u0015wa\u0013A4BNFiOq\u0017!?\u000e\u0005v\u0006v";
      bb[29] = "ZZ{\u0006cJ\u0002Lyt%,X\u0017r\u001bdK^J.E^";
      bb[30] = "UV\tzd\b\u0005Z\u0016z\t\u000b\u000e:L|m\u0018U]J!1Fo";
      bb[31] = ">\u0017y2\u000b4f\u0001{@_R5\u0017d=\f5|\rdx6bt\u0016izQ+n\u0016,@";
      bb[32] = "0\u0001q\u000b\\\u000e:\u0003k\u001ae7\u0001]|\u0013\u001dNxW~\t\f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, qr.class.getClassLoader());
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
            var12 = f(390763988413496L, 0L);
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
            var23 = f(390763988413496L, 0L);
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
            var23 = f(390763988413496L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 198 && var8 != 192 && var8 != 'n') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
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
         throw new RuntimeException("a/qr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
