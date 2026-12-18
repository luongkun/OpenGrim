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

public enum GM {
   private static final long a = odd.kQ(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   static double d(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 2
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast a/KO
      // 011: astore 1
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast a/pL
      // 018: astore 6
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast java/lang/Long
      // 020: invokevirtual java/lang/Long.longValue ()J
      // 023: lstore 4
      // 025: pop
      // 026: getstatic a/GM.a J
      // 029: lload 4
      // 02b: lxor
      // 02c: lstore 4
      // 02e: ldc2_w -1783298027829998876
      // 031: lload 4
      // 033: invokedynamic B (JJ)[La/AY; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 0
      // 039: bipush 0
      // 03a: aaload
      // 03b: aconst_null
      // 03c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 03f: pop
      // 040: astore 8
      // 042: aload 6
      // 044: aconst_null
      // 045: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 048: pop
      // 049: aload 6
      // 04b: aload 8
      // 04d: ifnull 07d
      // 050: ldc2_w -1783386360717703874
      // 053: lload 4
      // 055: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: dconst_0
      // 05b: dcmpg
      // 05c: ifle 0a6
      // 05f: goto 06d
      // 062: ldc2_w -1782991507912202881
      // 065: lload 4
      // 067: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 6
      // 06f: goto 07d
      // 072: ldc2_w -1782991507912202881
      // 075: lload 4
      // 077: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 8
      // 07f: ifnull 0de
      // 082: ldc2_w -1783008232023322562
      // 085: lload 4
      // 087: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: lconst_1
      // 08d: lload 4
      // 08f: lcmp
      // 090: ifge 0cc
      // 093: dconst_0
      // 094: dcmpg
      // 095: ifgt 0c0
      // 098: goto 0a6
      // 09b: ldc2_w -1782991507912202881
      // 09e: lload 4
      // 0a0: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: new java/lang/IllegalArgumentException
      // 0a9: dup
      // 0aa: aload 6
      // 0ac: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0af: pop
      // 0b0: aconst_null
      // 0b1: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0b4: athrow
      // 0b5: ldc2_w -1782991507912202881
      // 0b8: lload 4
      // 0ba: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aconst_null
      // 0c1: dload 2
      // 0c2: ldc2_w -1783205470390894786
      // 0c5: lload 4
      // 0c7: invokedynamic B (Ljava/lang/Object;DJJ)D bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: lconst_1
      // 0cd: lload 4
      // 0cf: lcmp
      // 0d0: ifgt 102
      // 0d3: aload 8
      // 0d5: ifnull 102
      // 0d8: dstore 2
      // 0d9: aload 1
      // 0da: aconst_null
      // 0db: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0de: pop
      // 0df: aload 1
      // 0e0: ldc2_w -1783135620869551651
      // 0e3: lload 4
      // 0e5: invokedynamic ô (JJ)La/KO; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: if_acmpne 101
      // 0ed: new java/lang/IllegalArgumentException
      // 0f0: dup
      // 0f1: aconst_null
      // 0f2: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0f5: athrow
      // 0f6: ldc2_w -1782991507912202881
      // 0f9: lload 4
      // 0fb: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: dload 2
      // 102: aload 8
      // 104: ifnonnull 13c
      // 107: ldc2_w -1782929024371818082
      // 10a: lload 4
      // 10c: invokedynamic B (JJ)Z bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ifeq 131
      // 114: goto 122
      // 117: ldc2_w -1782991507912202881
      // 11a: lload 4
      // 11c: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: bipush 0
      // 123: goto 132
      // 126: ldc2_w -1782991507912202881
      // 129: lload 4
      // 12b: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: bipush 1
      // 132: ldc2_w -1783255173444283403
      // 135: lload 4
      // 137: invokedynamic B (ZJJ)V bsm=a/GM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: dreturn
      // try (38 -> 51): 52 java/lang/IllegalArgumentException
      // try (45 -> 57): 58 java/lang/IllegalArgumentException
      // try (62 -> 74): 75 java/lang/IllegalArgumentException
      // try (64 -> 87): 87 java/lang/IllegalArgumentException
      // try (106 -> 117): 117 java/lang/IllegalArgumentException
      // try (122 -> 128): 129 java/lang/IllegalArgumentException
      // try (124 -> 135): 135 java/lang/IllegalArgumentException
   }

   static {
      long var0 = a ^ 65779409807533L;
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 0;
         case 1 -> 14;
         case 2 -> 16;
         case 3 -> 22;
         case 4 -> 57;
         case 5 -> 42;
         case 6 -> 52;
         case 7 -> 62;
         case 8 -> 44;
         case 9 -> 47;
         case 10 -> 29;
         case 11 -> 13;
         case 12 -> 35;
         case 13 -> 26;
         case 14 -> 30;
         case 15 -> 32;
         case 16 -> 18;
         case 17 -> 23;
         case 18 -> 24;
         case 19 -> 43;
         case 20 -> 28;
         case 21 -> 33;
         case 22 -> 25;
         case 23 -> 61;
         case 24 -> 36;
         case 25 -> 11;
         case 26 -> 21;
         case 27 -> 8;
         case 28 -> 3;
         case 29 -> 56;
         case 30 -> 7;
         case 31 -> 5;
         case 32 -> 20;
         case 33 -> 60;
         case 34 -> 59;
         case 35 -> 55;
         case 36 -> 2;
         case 37 -> 54;
         case 38 -> 4;
         case 39 -> 48;
         case 40 -> 38;
         case 41 -> 19;
         case 42 -> 12;
         case 43 -> 17;
         case 44 -> 50;
         case 45 -> 9;
         case 46 -> 49;
         case 47 -> 40;
         case 48 -> 15;
         case 49 -> 51;
         case 50 -> 46;
         case 51 -> 37;
         case 52 -> 45;
         case 53 -> 27;
         case 54 -> 58;
         case 55 -> 10;
         case 56 -> 1;
         case 57 -> 41;
         case 58 -> 39;
         case 59 -> 53;
         case 60 -> 63;
         case 61 -> 34;
         case 62 -> 6;
         default -> 31;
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
      b[0] = "=/P\u0011";
      b[1] = "Ja\u000bTJT*";
      b[2] = "\t\u001aTG";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "@\fO-";
      b[6] = double.class;
      c[6] = "java/lang/Double";
      b[7] = "~gsK";
      b[8] = "_i\r!|$Tf\u001cn\u0001<Ga\u0015'";
      b[9] = "i\u0015F}";
      b[10] = "@j\\t";
      b[11] = "0'O\u00113.;(^^T.6#^\u0011q\u0003(!L\u001dx,.\u0003A\u0013x2./V\u001e";
      b[12] = "\f`\f R.y@\u0007/Ca\u0018N\f$G;l";
      b[13] = "laVR@G\f";
      b[14] = ",V@R\u0000Z'YQ\u001daT,RUG";
      b[15] = "&6mb\u0011r 0mu*}\u0019jrk\u0013qu%3r\u0016\f(45m\u0010sp!\u007f\u007f*";
      b[16] = "f-6$n)f#'w\u0012&`Scx#;3(<8rf]";
      b[17] = "4r_9&:bgRI\r\u0001j2J%39nnTyL";
      b[18] = "uL#llH}I!fPPL\u0018*v*X+\u001ctp4(wK6~.K/\u001b00P";
      b[19] = "X5(,z9\u0006+0h\u0019+eg-(a)[d6wySYkfww(\u0006+7*\u0019oTk4zb0\u0014:i\u0014";
      b[20] = "lTP\u0005J\u001dc\u0018\n\u00142\u001aR\u0016N\u001cI\u00061\u0019\u0002FX";
      b[21] = "\u0006!\u000b]76\u0006/\u001a\u000eK9q_^\u0001z$S$\u0001A+y=";
      b[22] = "\u0004\\i\u0015oe\u0002Zi\u0002Tr;\u000fm_$&EBmT0\u001b\u0004W1\u0014ieIW:\u0000T";
      b[23] = "\u000egWl\u001fP\u0006bUf#P73^vY@P7\u0000pG0";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, GM.class.getClassLoader());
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
            var12 = b(994023711683825L, 0L);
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
            var23 = b(994023711683825L, 0L);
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
            var23 = b(994023711683825L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 228 && var8 != 244 && var8 != 255) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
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
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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
         throw new RuntimeException("a/GM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
