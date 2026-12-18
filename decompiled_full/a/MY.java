package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public non-sealed class MY extends My {
   private final kp Y;
   private final CharSequence R = new vF(this);
   private static AY[] q;
   private static final long a = odd.yU(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[25];
   private static final String[] g = new String[25];

   public MY(OB var1, int var2, Kw var3) {
      super(var1, var3);
      this.Y = new kp(var2);
   }

   @Override
   public void Z() {
      long var1 = a ^ 22753855372080L;
      b<"f">(this, "", 4201885378935165094L, var1);
   }

   public CharSequence E() {
      return this.R;
   }

   public void P(CharSequence param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MY.a J
      // 03: ldc2_w 7727165874046
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 47984190627721
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 4
      // 15: dup2
      // 16: bipush 32
      // 18: lshl
      // 19: bipush 40
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 5
      // 1f: dup2
      // 20: bipush 56
      // 22: lshl
      // 23: bipush 56
      // 25: lushr
      // 26: l2i
      // 27: istore 6
      // 29: pop2
      // 2a: dup2
      // 2b: ldc2_w 96426100256628
      // 2e: lxor
      // 2f: lstore 7
      // 31: pop2
      // 32: ldc2_w 6782272810064519508
      // 35: lload 2
      // 36: invokedynamic Í (JJ)Ljava/lang/String; bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: astore 9
      // 3d: aload 0
      // 3e: aload 9
      // 40: ifnonnull 7f
      // 43: aload 1
      // 44: lload 7
      // 46: bipush 2
      // 47: anewarray 74
      // 4a: dup_x2
      // 4b: dup_x2
      // 4c: pop
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: bipush 1
      // 51: swap
      // 52: aastore
      // 53: dup_x1
      // 54: swap
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: ldc2_w 6782128960552085421
      // 5b: lload 2
      // 5c: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ifeq ab
      // 64: goto 71
      // 67: ldc2_w 6780427749194974576
      // 6a: lload 2
      // 6b: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 0
      // 72: goto 7f
      // 75: ldc2_w 6780427749194974576
      // 78: lload 2
      // 79: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: iload 4
      // 81: iload 5
      // 83: iload 6
      // 85: i2b
      // 86: bipush 3
      // 87: anewarray 74
      // 8a: dup_x1
      // 8b: swap
      // 8c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8f: bipush 2
      // 90: swap
      // 91: aastore
      // 92: dup_x1
      // 93: swap
      // 94: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 97: bipush 1
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9f: bipush 0
      // a0: swap
      // a1: aastore
      // a2: ldc2_w 6781936690986279541
      // a5: lload 2
      // a6: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: return
      // try (37 -> 60): 61 a/Pl
      // try (40 -> 66): 67 a/Pl
   }

   public void y(CharSequence param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MY.a J
      // 03: ldc2_w 123483037956607
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 70265255053732
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 36263735658997
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -5143657891252058155
      // 1b: lload 2
      // 1c: invokedynamic Í (JJ)Ljava/lang/String; bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 0
      // 24: aload 8
      // 26: ifnonnull 65
      // 29: aload 1
      // 2a: lload 6
      // 2c: bipush 2
      // 2d: anewarray 74
      // 30: dup_x2
      // 31: dup_x2
      // 32: pop
      // 33: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36: bipush 1
      // 37: swap
      // 38: aastore
      // 39: dup_x1
      // 3a: swap
      // 3b: bipush 0
      // 3c: swap
      // 3d: aastore
      // 3e: ldc2_w -5143250332859612884
      // 41: lload 2
      // 42: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ifeq 7d
      // 4a: goto 57
      // 4d: ldc2_w -5144909211824479247
      // 50: lload 2
      // 51: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 0
      // 58: goto 65
      // 5b: ldc2_w -5144909211824479247
      // 5e: lload 2
      // 5f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: lload 4
      // 67: bipush 1
      // 68: anewarray 74
      // 6b: dup_x2
      // 6c: dup_x2
      // 6d: pop
      // 6e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 71: bipush 0
      // 72: swap
      // 73: aastore
      // 74: ldc2_w -5143146628814958150
      // 77: lload 2
      // 78: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/MY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: return
      // try (18 -> 41): 42 a/Pl
      // try (21 -> 47): 48 a/Pl
   }

   public kp l() {
      return this.Y;
   }

   private boolean W(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      String var10000 = b<"Í">(-1148963050587549883L, var2);
      long var6 = b<"f">(this.Y, -1148783268228234173L, var2);
      String var5 = var10000;

      try {
         b<"f">(this.Y, (CharSequence)Objects.requireNonNull(var1[0], (String)null), -1148733195668408734L, var2);
         long var11;
         int var10 = (var11 = b<"f">(this.Y, -1148783268228234173L, var2) - var6) == 0L ? 0 : (var11 < 0L ? -1 : 1);
         if (var5 != null) {
            return (boolean)var10;
         }

         if (var10) {
            return true;
         }
      } catch (Pl var8) {
         throw b<"Í">(var8, -1150245277199340703L, var2);
      }

      return false;
   }

   public static void G(AY[] var0) {
      q = var0;
   }

   public static AY[] S() {
      return q;
   }

   static {
      long var0 = a ^ 37836796087490L;
      a();
      if (b<"Í">(982074169529853848L, var0) == null) {
         b<"Í">(new AY[1], 982635700337114664L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 46;
         case 1 -> 37;
         case 2 -> 48;
         case 3 -> 27;
         case 4 -> 19;
         case 5 -> 18;
         case 6 -> 36;
         case 7 -> 1;
         case 8 -> 17;
         case 9 -> 7;
         case 10 -> 34;
         case 11 -> 21;
         case 12 -> 9;
         case 13 -> 50;
         case 14 -> 33;
         case 15 -> 31;
         case 16 -> 8;
         case 17 -> 63;
         case 18 -> 0;
         case 19 -> 54;
         case 20 -> 35;
         case 21 -> 2;
         case 22 -> 5;
         case 23 -> 53;
         case 24 -> 58;
         case 25 -> 32;
         case 26 -> 38;
         case 27 -> 40;
         case 28 -> 42;
         case 29 -> 26;
         case 30 -> 23;
         case 31 -> 44;
         case 32 -> 12;
         case 33 -> 30;
         case 34 -> 43;
         case 35 -> 28;
         case 36 -> 51;
         case 37 -> 59;
         case 38 -> 61;
         case 39 -> 13;
         case 40 -> 49;
         case 41 -> 22;
         case 42 -> 3;
         case 43 -> 4;
         case 44 -> 14;
         case 45 -> 10;
         case 46 -> 16;
         case 47 -> 52;
         case 48 -> 29;
         case 49 -> 57;
         case 50 -> 24;
         case 51 -> 60;
         case 52 -> 55;
         case 53 -> 6;
         case 54 -> 11;
         case 55 -> 15;
         case 56 -> 25;
         case 57 -> 39;
         case 58 -> 47;
         case 59 -> 41;
         case 60 -> 20;
         case 61 -> 45;
         case 62 -> 62;
         default -> 56;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = ".\u000fW\u000b";
      d[1] = "~ V\u0015";
      d[2] = "I:\u001f\u0004";
      d[3] = "\u0003+#'\u001c}\b$2hae\u001b#;!";
      d[4] = ";\u0016\u0018{YmN6\u0013tH\"/8\u0018\u007fLx[";
      d[5] = void.class;
      g[5] = "java/lang/Void";
      d[6] = "\u001b\n$\\\u0014\u0019n*/S\u0005V\u000f$$X\u0001\f{";
      d[7] = boolean.class;
      g[7] = "java/lang/Boolean";
      d[8] = "ny_ ";
      d[9] = "d@o0agoO~\u007f\fcoSJ4>~kOz4";
      d[10] = long.class;
      g[10] = "java/lang/Long";
      d[11] = "\u0014\u0015\u000bY4At";
      d[12] = "+TTA\u0017WK";
      d[13] = "\u0007n\u001a/\\XrN\u0011 M\u0017\u0013@\u001a+IMg";
      d[14] = "\u007f\u0001\u007f%\u0017Vt\u000enjvX\u007f\u0005j0";
      d[15] = "}YnvHAy\u001c&O\u001e<.Jd0\u0016BzJ?)w\u0005{\u0016+.\tQ{M2O";
      d[16] = "`fz\"t\u001ed#2\u001b\u0004c:fxus\u000eneypKXhz\" s\nx',\u001b";
      d[17] = "95\t$\u00010qrA$~(\u0000rW%\u001f2z9Lf\u0002O";
      d[18] = "\u0015\u0013H0G7THC|v\u001c+\u0010\t;\u0017\"Y\u001eKp\bR\u0010LZ#MjB\\\u0007-v";
      d[19] = "q1\u0014Wv]0j\u001f\u001bG`O3X\u001c?\u0007ql\u0002T~8";
      d[20] = "!t\u001bt{\u001f%1SM\u001cbu;[,4\u0010{y\u00103DY)hCv|\u000b95MM";
      d[21] = "L8yW{7H}1n*J\u0017)?\u0004>:Mz8\u0016DqD$!U|#Ty/n";
      d[22] = "\u001fK=$(\u0018\u001b\u000eu\u001dxeDZ{wm\u0015\u001e\t|e\u0017^\u0017We&/\f\u0007\nk\u001d";
      d[23] = " <\u000e6\u0000\u000f$yF\u000f`r{-HeE\u0002!~Ow?O#{^d\\\u000fq.K\u000f";
      d[24] = "._\u001c\u0012\u0007n*\u001aT+c\u0013t_\u001eE\u0000~ \\\u001f@8";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, MY.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1048036498547914L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1048036498547914L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1048036498547914L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != '$' && var8 != 'e' && var8 != 248) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 205) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
         throw new RuntimeException("a/MY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
