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

public class IJ extends OB {
   public final Mk iE;
   public final Mk ig;
   public final Mk iu;
   public final Mk ik;
   private static final long ab = odd.aX(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[20];
   private static final String[] db = new String[20];

   public IJ() {
      long var1 = ab ^ 56081906891391L;
      super();
      this.iE = new Mk(this, 0.0F, b<"b">(8948554517927880707L, var1));
      this.ig = new Mk(this, 0.0F, b<"b">(8948554517927880707L, var1));
      this.iu = new Mk(this, 0.0F, b<"b">(8948554517927880707L, var1));
      this.ik = new Mk(this, 0.0F, b<"b">(8948554517927880707L, var1));
   }

   @Override
   protected int W() {
      return 1;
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
      // 000: getstatic a/IJ.ab J
      // 003: ldc2_w 5923030795335
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -9072677512892262716
      // 00c: lload 5
      // 00e: invokedynamic º (JJ)[Ljava/lang/String; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: aload 0
      // 016: fload 2
      // 017: aload 7
      // 019: ifnull 03f
      // 01c: invokestatic java/lang/Float.isFinite (F)Z
      // 01f: ifeq 042
      // 022: goto 030
      // 025: ldc2_w -9072779147663998920
      // 028: lload 5
      // 02a: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: fload 2
      // 031: goto 03f
      // 034: ldc2_w -9072779147663998920
      // 037: lload 5
      // 039: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: goto 043
      // 042: fload 1
      // 043: fload 4
      // 045: aload 7
      // 047: ifnull 06e
      // 04a: invokestatic java/lang/Float.isFinite (F)Z
      // 04d: ifeq 071
      // 050: goto 05e
      // 053: ldc2_w -9072779147663998920
      // 056: lload 5
      // 058: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: fload 4
      // 060: goto 06e
      // 063: ldc2_w -9072779147663998920
      // 066: lload 5
      // 068: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: goto 072
      // 071: fload 3
      // 072: ldc2_w -9074640261962833105
      // 075: lload 5
      // 077: invokedynamic ñ (Ljava/lang/Object;FFJJ)V bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 0
      // 07d: aload 7
      // 07f: ifnull 0b5
      // 082: ldc2_w -9074522689253291382
      // 085: lload 5
      // 087: invokedynamic ñ (Ljava/lang/Object;JJ)I bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifne 0a9
      // 08f: goto 09d
      // 092: ldc2_w -9072779147663998920
      // 095: lload 5
      // 097: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: return
      // 09e: ldc2_w -9072779147663998920
      // 0a1: lload 5
      // 0a3: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: bipush 0
      // 0ab: ldc2_w -9074556192310883128
      // 0ae: lload 5
      // 0b0: invokedynamic ñ (Ljava/lang/Object;IJJ)La/OB; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: astore 8
      // 0b7: fconst_0
      // 0b8: aload 0
      // 0b9: getfield a/IJ.iu La/Mk;
      // 0bc: ldc2_w -9074702143540975867
      // 0bf: lload 5
      // 0c1: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: invokestatic java/lang/Math.max (FF)F
      // 0c9: fstore 9
      // 0cb: fconst_0
      // 0cc: aload 0
      // 0cd: getfield a/IJ.ik La/Mk;
      // 0d0: ldc2_w -9074702143540975867
      // 0d3: lload 5
      // 0d5: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: invokestatic java/lang/Math.max (FF)F
      // 0dd: fstore 10
      // 0df: aload 8
      // 0e1: fload 9
      // 0e3: fload 9
      // 0e5: aload 7
      // 0e7: ifnull 10d
      // 0ea: fconst_0
      // 0eb: fcmpl
      // 0ec: ifle 110
      // 0ef: goto 0fd
      // 0f2: ldc2_w -9072779147663998920
      // 0f5: lload 5
      // 0f7: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: fload 9
      // 0ff: goto 10d
      // 102: ldc2_w -9072779147663998920
      // 105: lload 5
      // 107: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: goto 112
      // 110: ldc Infinity
      // 112: fload 10
      // 114: fload 10
      // 116: aload 7
      // 118: ifnull 13e
      // 11b: fconst_0
      // 11c: fcmpl
      // 11d: ifle 141
      // 120: goto 12e
      // 123: ldc2_w -9072779147663998920
      // 126: lload 5
      // 128: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: fload 10
      // 130: goto 13e
      // 133: ldc2_w -9072779147663998920
      // 136: lload 5
      // 138: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: goto 143
      // 141: ldc Infinity
      // 143: ldc2_w -9072909042550058107
      // 146: lload 5
      // 148: invokedynamic ñ (Ljava/lang/Object;FFFFJJ)V bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 0
      // 14e: aload 8
      // 150: aload 0
      // 151: getfield a/IJ.iE La/Mk;
      // 154: ldc2_w -9074702143540975867
      // 157: lload 5
      // 159: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: aload 0
      // 15f: getfield a/IJ.ig La/Mk;
      // 162: ldc2_w -9074702143540975867
      // 165: lload 5
      // 167: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w -9072567409548136423
      // 16f: lload 5
      // 171: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/IJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: return
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 20): 21 a/Pl
      // try (27 -> 32): 33 a/Pl
      // try (30 -> 38): 39 a/Pl
      // try (45 -> 55): 56 a/Pl
      // try (51 -> 61): 61 a/Pl
      // try (87 -> 95): 96 a/Pl
      // try (92 -> 101): 102 a/Pl
      // try (108 -> 115): 116 a/Pl
      // try (112 -> 121): 122 a/Pl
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
         case 0 -> 63;
         case 1 -> 51;
         case 2 -> 49;
         case 3 -> 46;
         case 4 -> 10;
         case 5 -> 60;
         case 6 -> 32;
         case 7 -> 37;
         case 8 -> 50;
         case 9 -> 31;
         case 10 -> 9;
         case 11 -> 42;
         case 12 -> 20;
         case 13 -> 8;
         case 14 -> 3;
         case 15 -> 0;
         case 16 -> 35;
         case 17 -> 16;
         case 18 -> 41;
         case 19 -> 43;
         case 20 -> 57;
         case 21 -> 14;
         case 22 -> 62;
         case 23 -> 6;
         case 24 -> 52;
         case 25 -> 18;
         case 26 -> 23;
         case 27 -> 47;
         case 28 -> 4;
         case 29 -> 38;
         case 30 -> 29;
         case 31 -> 33;
         case 32 -> 27;
         case 33 -> 2;
         case 34 -> 17;
         case 35 -> 55;
         case 36 -> 28;
         case 37 -> 19;
         case 38 -> 5;
         case 39 -> 1;
         case 40 -> 56;
         case 41 -> 36;
         case 42 -> 54;
         case 43 -> 40;
         case 44 -> 15;
         case 45 -> 13;
         case 46 -> 34;
         case 47 -> 7;
         case 48 -> 48;
         case 49 -> 21;
         case 50 -> 25;
         case 51 -> 53;
         case 52 -> 24;
         case 53 -> 59;
         case 54 -> 30;
         case 55 -> 39;
         case 56 -> 58;
         case 57 -> 11;
         case 58 -> 61;
         case 59 -> 22;
         case 60 -> 44;
         case 61 -> 12;
         case 62 -> 26;
         default -> 45;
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
      bb[0] = "%*.1";
      bb[1] = "Wl\u001eM";
      bb[2] = ")\nzF";
      bb[3] = "s\u001a\u001am";
      bb[4] = float.class;
      db[4] = "java/lang/Float";
      bb[5] = void.class;
      db[5] = "java/lang/Void";
      bb[6] = int.class;
      db[6] = "java/lang/Integer";
      bb[7] = "P5V8";
      bb[8] = "\u000b\u0013Es\u0014:~3N|\u0005u\u0003+]{\f<k";
      bb[9] = "k=\u0004\u0011";
      bb[10] = "A\b\f\u0015!bJ\u0007\u001dZ@lA\f\u0019\u0000";
      bb[11] = "R\u0018/*7\u0003\u0014Y?(\r\u0001h\u001d~3vKXA~~o{S\u0017?8=K\u000f\u0017r!\r@YV4s=\u001cY\u001b-C6J\u0018]\u007fsjJUDO\u007f4AULp)u\u0018U&";
      bb[12] = "N{#\u0004\u001d-Cv>\u0006plsz*\u0017Je\u0002.cY\u0000\u0017";
      bb[13] = "V\u0007iB\u0019hJ\u0010e&\u0017\u0016\u001d\u0006f\u0016\u0002m\u0015\u0016p@~/]\u0013:Z\u0005'M\u0005l&";
      bb[14] = "AK\u00105'\u0007]\\\u001cQ\u0001y\t\r\u00138z\u0001OL\u0003:@B\u0002C\bap\u001e\u0002\u000e\u0011Q{HCHCa'H\u000eQsmyC\u000eYL;8\u001a\u000e3";
      bb[15] = "\u000639SdrXs$)k\u0012\u000639SdrXs$";
      bb[16] = "\u0001:i;AQ\u001d-e_g/Hsz$\u0016\u001f\u0014s7=&\u0014B2qo\u0016HB\u007fh_\u001a\u0016I\u007f``LW\u0010\u007f\n";
      bb[17] = "M6\u0007\u0017\u001c\u001fK;\u0000O%\"sq]\u0003^LC-]NG|";
      bb[18] = "%\u0014<S`j9\u000307w\u0014k\u000b<Wihh\r=N\u0007";
      bb[19] = "_\u00026;}'C\u0015:_YY\u0011\u001d6?t%\u0012\u001b7&\u001ac\u0013\u001a<eb%R\n>_";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, IJ.class.getClassLoader());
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
            var12 = f(767908804663472L, 0L);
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
            var23 = f(767908804663472L, 0L);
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
            var23 = f(767908804663472L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 'K' && var8 != 'b' && var8 != 231) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/IJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
