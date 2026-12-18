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

class VV extends Vb {
   final O_ this$0;
   private static final long a = odd.qF(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private VV(O_ var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/VV.a J
      // 003: ldc2_w 54451434415908
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4967497964881509899
      // 00b: lload 1
      // 00c: invokedynamic õ (JJ)[I bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnonnull 0db
      // 017: getfield a/VV.this$0 La/O_;
      // 01a: invokevirtual a/O_.q ()La/f;
      // 01d: ifnull 0cd
      // 020: goto 02d
      // 023: ldc2_w 4967696456988528156
      // 026: lload 1
      // 027: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: athrow
      // 02d: aload 0
      // 02e: aload 3
      // 02f: ifnonnull 0db
      // 032: goto 03f
      // 035: ldc2_w 4967696456988528156
      // 038: lload 1
      // 039: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: getfield a/VV.this$0 La/O_;
      // 042: getfield a/O_.ij La/Le;
      // 045: ifnull 0cd
      // 048: goto 055
      // 04b: ldc2_w 4967696456988528156
      // 04e: lload 1
      // 04f: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: aload 3
      // 057: ifnonnull 0db
      // 05a: goto 067
      // 05d: ldc2_w 4967696456988528156
      // 060: lload 1
      // 061: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: getfield a/VV.this$0 La/O_;
      // 06a: getfield a/O_.iQ La/Le;
      // 06d: ifnull 0cd
      // 070: goto 07d
      // 073: ldc2_w 4967696456988528156
      // 076: lload 1
      // 077: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: aload 3
      // 07f: ifnonnull 0db
      // 082: goto 08f
      // 085: ldc2_w 4967696456988528156
      // 088: lload 1
      // 089: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: getfield a/VV.this$0 La/O_;
      // 092: getfield a/O_.ie La/Le;
      // 095: ifnull 0cd
      // 098: goto 0a5
      // 09b: ldc2_w 4967696456988528156
      // 09e: lload 1
      // 09f: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: aload 3
      // 0a7: ifnonnull 0ec
      // 0aa: goto 0b7
      // 0ad: ldc2_w 4967696456988528156
      // 0b0: lload 1
      // 0b1: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: getfield a/VV.this$0 La/O_;
      // 0ba: getfield a/O_.ir La/Ln;
      // 0bd: ifnonnull 0e4
      // 0c0: goto 0cd
      // 0c3: ldc2_w 4967696456988528156
      // 0c6: lload 1
      // 0c7: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: goto 0db
      // 0d1: ldc2_w 4967696456988528156
      // 0d4: lload 1
      // 0d5: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: getfield a/VV.this$0 La/O_;
      // 0de: aconst_null
      // 0df: putfield a/O_.il La/f;
      // 0e2: bipush 0
      // 0e3: ireturn
      // 0e4: aload 0
      // 0e5: getfield a/VV.this$0 La/O_;
      // 0e8: invokestatic a/O_.S (La/O_;)V
      // 0eb: aload 0
      // 0ec: getfield a/VV.this$0 La/O_;
      // 0ef: getfield a/O_.ij La/Le;
      // 0f2: invokevirtual a/Le.K ()Z
      // 0f5: aload 3
      // 0f6: ifnonnull 1a2
      // 0f9: ifne 194
      // 0fc: goto 109
      // 0ff: ldc2_w 4967696456988528156
      // 102: lload 1
      // 103: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 0
      // 10a: getfield a/VV.this$0 La/O_;
      // 10d: getfield a/O_.iQ La/Le;
      // 110: invokevirtual a/Le.K ()Z
      // 113: aload 3
      // 114: ifnonnull 1a2
      // 117: goto 124
      // 11a: ldc2_w 4967696456988528156
      // 11d: lload 1
      // 11e: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: ifne 194
      // 127: goto 134
      // 12a: ldc2_w 4967696456988528156
      // 12d: lload 1
      // 12e: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 0
      // 135: getfield a/VV.this$0 La/O_;
      // 138: getfield a/O_.ie La/Le;
      // 13b: invokevirtual a/Le.K ()Z
      // 13e: aload 3
      // 13f: ifnonnull 1a2
      // 142: goto 14f
      // 145: ldc2_w 4967696456988528156
      // 148: lload 1
      // 149: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: ifne 194
      // 152: goto 15f
      // 155: ldc2_w 4967696456988528156
      // 158: lload 1
      // 159: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: aload 0
      // 160: getfield a/VV.this$0 La/O_;
      // 163: getfield a/O_.ir La/Ln;
      // 166: invokevirtual a/Ln.q ()I
      // 169: aload 3
      // 16a: ifnonnull 1a2
      // 16d: goto 17a
      // 170: ldc2_w 4967696456988528156
      // 173: lload 1
      // 174: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: aload 0
      // 17b: getfield a/VV.this$0 La/O_;
      // 17e: getfield a/O_.ir La/Ln;
      // 181: invokevirtual a/Ln.Q ()I
      // 184: if_icmpeq 1a5
      // 187: goto 194
      // 18a: ldc2_w 4967696456988528156
      // 18d: lload 1
      // 18e: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: bipush 1
      // 195: goto 1a2
      // 198: ldc2_w 4967696456988528156
      // 19b: lload 1
      // 19c: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: goto 1a6
      // 1a5: bipush 0
      // 1a6: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (19 -> 30): 31 a/Pl
      // try (27 -> 38): 39 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (43 -> 54): 55 a/Pl
      // try (51 -> 62): 63 a/Pl
      // try (59 -> 70): 71 a/Pl
      // try (67 -> 78): 79 a/Pl
      // try (75 -> 84): 85 a/Pl
      // try (98 -> 104): 105 a/Pl
      // try (103 -> 115): 116 a/Pl
      // try (109 -> 121): 122 a/Pl
      // try (120 -> 132): 133 a/Pl
      // try (126 -> 138): 139 a/Pl
      // try (137 -> 149): 150 a/Pl
      // try (143 -> 159): 160 a/Pl
      // try (154 -> 165): 166 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 12;
         case 1 -> 62;
         case 2 -> 13;
         case 3 -> 38;
         case 4 -> 46;
         case 5 -> 33;
         case 6 -> 1;
         case 7 -> 50;
         case 8 -> 60;
         case 9 -> 16;
         case 10 -> 30;
         case 11 -> 25;
         case 12 -> 43;
         case 13 -> 0;
         case 14 -> 18;
         case 15 -> 44;
         case 16 -> 5;
         case 17 -> 17;
         case 18 -> 26;
         case 19 -> 53;
         case 20 -> 22;
         case 21 -> 47;
         case 22 -> 52;
         case 23 -> 28;
         case 24 -> 6;
         case 25 -> 21;
         case 26 -> 54;
         case 27 -> 48;
         case 28 -> 51;
         case 29 -> 45;
         case 30 -> 23;
         case 31 -> 35;
         case 32 -> 3;
         case 33 -> 10;
         case 34 -> 24;
         case 35 -> 56;
         case 36 -> 39;
         case 37 -> 11;
         case 38 -> 32;
         case 39 -> 49;
         case 40 -> 19;
         case 41 -> 14;
         case 42 -> 59;
         case 43 -> 36;
         case 44 -> 37;
         case 45 -> 34;
         case 46 -> 63;
         case 47 -> 20;
         case 48 -> 8;
         case 49 -> 40;
         case 50 -> 9;
         case 51 -> 55;
         case 52 -> 61;
         case 53 -> 4;
         case 54 -> 15;
         case 55 -> 58;
         case 56 -> 29;
         case 57 -> 31;
         case 58 -> 42;
         case 59 -> 27;
         case 60 -> 7;
         case 61 -> 57;
         case 62 -> 41;
         default -> 2;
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

   private static void b() {
      b[0] = "qM\u0006)";
      b[1] = "\tJ{3";
      b[2] = "\u001a_\u0017\t\u001f";
      b[3] = ",_";
      b[4] = "ZXy,q4QWhc\u0010:Z\\l9";
      b[5] = ";*\u0002\u000b\u0000\u0016>/\u0005Ig\u0002\u0002h\u0002\b\u0005\u0001l-\u000eH]|";
      b[6] = "g\u000bR9B!>\\\u001e\t\u0012C.\u000fRiF'8\u0000\u001e\t\u0002*k\u0006Sm\u0014%'f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, VV.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(297649668145918L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(297649668145918L, 0L);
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
            var23 = f(297649668145918L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 162 && var8 != 241 && var8 != 'O') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/VV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
