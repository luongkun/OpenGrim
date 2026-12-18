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

public class o4 {
   private final int j;
   private final int m;
   private final int G;
   private final int e;
   private final int p;
   private final int i;
   private static final long a = odd.vb(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public o4(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.j = Math.min(var1, var4);
      this.m = Math.min(var2, var5);
      this.G = Math.min(var3, var6);
      this.e = Math.max(var1, var4);
      this.p = Math.max(var2, var5);
      this.i = Math.max(var3, var6);
   }

   public boolean B(int param1, int param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/o4.a J
      // 03: ldc2_w 31468068816415
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -5177719553748045992
      // 0c: lload 5
      // 0e: invokedynamic M (JJ)[La/AY; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: getfield a/o4.e I
      // 19: aload 7
      // 1b: ifnonnull 42
      // 1e: iload 1
      // 1f: if_icmplt be
      // 22: goto 30
      // 25: ldc2_w -5177455528577006234
      // 28: lload 5
      // 2a: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: getfield a/o4.j I
      // 34: goto 42
      // 37: ldc2_w -5177455528577006234
      // 3a: lload 5
      // 3c: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 7
      // 44: ifnonnull 7e
      // 47: iload 3
      // 48: if_icmpgt be
      // 4b: goto 59
      // 4e: ldc2_w -5177455528577006234
      // 51: lload 5
      // 53: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: aload 7
      // 5c: ifnonnull 91
      // 5f: goto 6d
      // 62: ldc2_w -5177455528577006234
      // 65: lload 5
      // 67: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: getfield a/o4.i I
      // 70: goto 7e
      // 73: ldc2_w -5177455528577006234
      // 76: lload 5
      // 78: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: iload 2
      // 7f: if_icmplt be
      // 82: aload 0
      // 83: goto 91
      // 86: ldc2_w -5177455528577006234
      // 89: lload 5
      // 8b: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: getfield a/o4.G I
      // 94: aload 7
      // 96: ifnonnull bb
      // 99: iload 4
      // 9b: if_icmpgt be
      // 9e: goto ac
      // a1: ldc2_w -5177455528577006234
      // a4: lload 5
      // a6: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: bipush 1
      // ad: goto bb
      // b0: ldc2_w -5177455528577006234
      // b3: lload 5
      // b5: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: goto bf
      // be: bipush 0
      // bf: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 21): 22 a/Pl
      // try (26 -> 30): 31 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (35 -> 44): 45 a/Pl
      // try (49 -> 52): 53 a/Pl
      // try (57 -> 62): 63 a/Pl
      // try (60 -> 68): 69 a/Pl
   }

   public boolean Y(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/o4.a J
      // 003: ldc2_w 69369855240551
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -7539825162195779552
      // 00c: lload 4
      // 00e: invokedynamic M (JJ)[La/AY; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: iload 1
      // 016: aload 6
      // 018: ifnonnull 03f
      // 01b: aload 0
      // 01c: getfield a/o4.j I
      // 01f: if_icmplt 10f
      // 022: goto 030
      // 025: ldc2_w -7539632530068264418
      // 028: lload 4
      // 02a: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: iload 1
      // 031: goto 03f
      // 034: ldc2_w -7539632530068264418
      // 037: lload 4
      // 039: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 0
      // 040: aload 6
      // 042: ifnonnull 069
      // 045: getfield a/o4.e I
      // 048: if_icmpgt 10f
      // 04b: goto 059
      // 04e: ldc2_w -7539632530068264418
      // 051: lload 4
      // 053: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: iload 3
      // 05a: aload 0
      // 05b: goto 069
      // 05e: ldc2_w -7539632530068264418
      // 061: lload 4
      // 063: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 6
      // 06b: ifnonnull 0a5
      // 06e: getfield a/o4.G I
      // 071: if_icmplt 10f
      // 074: goto 082
      // 077: ldc2_w -7539632530068264418
      // 07a: lload 4
      // 07c: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: iload 3
      // 083: aload 6
      // 085: ifnonnull 0ba
      // 088: goto 096
      // 08b: ldc2_w -7539632530068264418
      // 08e: lload 4
      // 090: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: goto 0a5
      // 09a: ldc2_w -7539632530068264418
      // 09d: lload 4
      // 09f: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: getfield a/o4.i I
      // 0a8: if_icmpgt 10f
      // 0ab: iload 2
      // 0ac: goto 0ba
      // 0af: ldc2_w -7539632530068264418
      // 0b2: lload 4
      // 0b4: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 6
      // 0bc: ifnonnull 0e3
      // 0bf: aload 0
      // 0c0: getfield a/o4.m I
      // 0c3: if_icmplt 10f
      // 0c6: goto 0d4
      // 0c9: ldc2_w -7539632530068264418
      // 0cc: lload 4
      // 0ce: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: iload 2
      // 0d5: goto 0e3
      // 0d8: ldc2_w -7539632530068264418
      // 0db: lload 4
      // 0dd: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 6
      // 0e5: ifnonnull 10c
      // 0e8: aload 0
      // 0e9: getfield a/o4.p I
      // 0ec: if_icmpgt 10f
      // 0ef: goto 0fd
      // 0f2: ldc2_w -7539632530068264418
      // 0f5: lload 4
      // 0f7: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: bipush 1
      // 0fe: goto 10c
      // 101: ldc2_w -7539632530068264418
      // 104: lload 4
      // 106: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/o4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: goto 110
      // 10f: bipush 0
      // 110: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 37): 38 a/Pl
      // try (42 -> 46): 47 a/Pl
      // try (44 -> 54): 55 a/Pl
      // try (51 -> 60): 61 a/Pl
      // try (65 -> 68): 69 a/Pl
      // try (73 -> 78): 79 a/Pl
      // try (75 -> 84): 85 a/Pl
      // try (89 -> 94): 95 a/Pl
      // try (91 -> 100): 101 a/Pl
   }

   public int O() {
      return this.j;
   }

   public int S() {
      return this.m;
   }

   public int b() {
      return this.G;
   }

   public int z() {
      return this.e;
   }

   public int v() {
      return this.p;
   }

   public int G() {
      return this.i;
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 7;
         case 1 -> 43;
         case 2 -> 6;
         case 3 -> 19;
         case 4 -> 41;
         case 5 -> 35;
         case 6 -> 50;
         case 7 -> 44;
         case 8 -> 47;
         case 9 -> 29;
         case 10 -> 34;
         case 11 -> 4;
         case 12 -> 2;
         case 13 -> 30;
         case 14 -> 51;
         case 15 -> 21;
         case 16 -> 52;
         case 17 -> 28;
         case 18 -> 5;
         case 19 -> 3;
         case 20 -> 55;
         case 21 -> 33;
         case 22 -> 45;
         case 23 -> 24;
         case 24 -> 31;
         case 25 -> 56;
         case 26 -> 1;
         case 27 -> 10;
         case 28 -> 18;
         case 29 -> 8;
         case 30 -> 61;
         case 31 -> 62;
         case 32 -> 48;
         case 33 -> 32;
         case 34 -> 20;
         case 35 -> 54;
         case 36 -> 37;
         case 37 -> 27;
         case 38 -> 53;
         case 39 -> 14;
         case 40 -> 39;
         case 41 -> 23;
         case 42 -> 36;
         case 43 -> 42;
         case 44 -> 22;
         case 45 -> 60;
         case 46 -> 13;
         case 47 -> 16;
         case 48 -> 49;
         case 49 -> 12;
         case 50 -> 15;
         case 51 -> 26;
         case 52 -> 63;
         case 53 -> 46;
         case 54 -> 11;
         case 55 -> 17;
         case 56 -> 38;
         case 57 -> 9;
         case 58 -> 58;
         case 59 -> 59;
         case 60 -> 57;
         case 61 -> 40;
         case 62 -> 0;
         default -> 25;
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
      b[0] = "7EVG";
      b[1] = "j$\u0016!U_\n";
      b[2] = "Pu\u0014A";
      b[3] = "ATld";
      b[4] = "\u0002\t\u0003l0\u0010\t\u0006\u0012#Q\u001e\u0002\r\u0016y";
      b[5] = "\u000by\r~RH\u0005!J\u001e]q\u0011/\u0016rM\u0011\u0002q\u000f\u001e";
      b[6] = "]-\u0000G\u001a@[g\u0016AbSdm\u000eJZV\u0018o\u001f\u001a\u001d:^7\u0002\u001e\u000eF\\&RYb";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, o4.class.getClassLoader());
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
            var12 = b(351774217640337L, 0L);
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
            var23 = b(351774217640337L, 0L);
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
            var23 = b(351774217640337L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 181 && var8 != 'K' && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/o4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
