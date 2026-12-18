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

public enum ck {
   private static final long a = odd.MO(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   public static double c(String var0, double var1) {
      try {
         if (!Double.isFinite(var1)) {
            Object var10002 = null;
            throw new IllegalArgumentException((String)null);
         } else {
            return var1;
         }
      } catch (IllegalArgumentException var3) {
         throw a(var3);
      }
   }

   public static double d(String var0, double var1) {
      long var3 = a ^ 49946968589872L;

      try {
         a<"¤">(null, var1, 7105307695575224091L, var3);
         if (var1 < 0.0) {
            Object var10002 = null;
            throw new IllegalArgumentException((String)null);
         } else {
            return var1;
         }
      } catch (IllegalArgumentException var5) {
         throw a<"¤">(var5, 7105627932323573753L, var3);
      }
   }

   public static double p(String var0, double var1) {
      long var3 = a ^ 59203005217975L;
      a<"¤">(null, var1, 1737271259145057692L, var3);
      return Math.clamp(var1, 0.0, 1.0);
   }

   public static double n(String param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: dload 1
      // 01: dconst_0
      // 02: dcmpl
      // 03: iflt 13
      // 06: dload 1
      // 07: dconst_1
      // 08: dcmpg
      // 09: ifle 24
      // 0c: goto 13
      // 0f: invokestatic a/ck.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 12: athrow
      // 13: new java/lang/IllegalArgumentException
      // 16: dup
      // 17: aconst_null
      // 18: dload 1
      // 19: pop2
      // 1a: pop
      // 1b: aconst_null
      // 1c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1f: athrow
      // 20: invokestatic a/ck.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 23: athrow
      // 24: dload 1
      // 25: dreturn
      // try (0 -> 8): 9 java/lang/IllegalArgumentException
      // try (4 -> 20): 20 java/lang/IllegalArgumentException
   }

   public static double t(String param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ck.a J
      // 03: ldc2_w 6258133537166
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -783050386845726262
      // 0b: lload 3
      // 0c: invokedynamic ¤ (JJ)[I bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aconst_null
      // 12: dload 1
      // 13: ldc2_w -782158039856850779
      // 16: lload 3
      // 17: invokedynamic ¤ (Ljava/lang/Object;DJJ)D bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: pop2
      // 1d: astore 5
      // 1f: dload 1
      // 20: dconst_0
      // 21: invokestatic java/lang/Math.max (DD)D
      // 24: aload 5
      // 26: ifnull 5a
      // 29: ldc2_w -782125987326806635
      // 2c: lload 3
      // 2d: invokedynamic ¤ (JJ)Z bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifeq 50
      // 35: goto 42
      // 38: ldc2_w -782946659964487609
      // 3b: lload 3
      // 3c: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: bipush 0
      // 43: goto 51
      // 46: ldc2_w -782946659964487609
      // 49: lload 3
      // 4a: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: bipush 1
      // 51: ldc2_w -782884699601586559
      // 54: lload 3
      // 55: invokedynamic ¤ (ZJJ)V bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: dreturn
      // try (14 -> 23): 24 java/lang/IllegalArgumentException
      // try (19 -> 30): 30 java/lang/IllegalArgumentException
   }

   public static int R(String param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ck.a J
      // 03: ldc2_w 48495032318658
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2418958049480072570
      // 0b: lload 2
      // 0c: invokedynamic ¤ (JJ)[I bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: iload 1
      // 14: aload 4
      // 16: ifnonnull 41
      // 19: ifgt 40
      // 1c: goto 29
      // 1f: ldc2_w -2418921719893601525
      // 22: lload 2
      // 23: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: new java/lang/IllegalArgumentException
      // 2c: dup
      // 2d: aconst_null
      // 2e: iload 1
      // 2f: pop
      // 30: pop
      // 31: aconst_null
      // 32: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 35: athrow
      // 36: ldc2_w -2418921719893601525
      // 39: lload 2
      // 3a: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: iload 1
      // 41: ireturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (11 -> 26): 26 java/lang/IllegalArgumentException
   }

   public static String L(String var0, String var1) {
      try {
         Objects.requireNonNull(var1, null);
         if (var1.isBlank()) {
            Object var10002 = null;
            Object var10003 = null;
            throw new IllegalArgumentException((String)null);
         } else {
            return var1;
         }
      } catch (IllegalArgumentException var2) {
         throw a(var2);
      }
   }

   public static <T> List<T> M(String param0, List<T> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: aconst_null
      // 02: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 05: pop
      // 06: bipush 0
      // 07: istore 2
      // 08: iload 2
      // 09: aload 1
      // 0a: invokeinterface java/util/List.size ()I 1
      // 0f: if_icmpge 3a
      // 12: aload 1
      // 13: iload 2
      // 14: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 19: ifnonnull 34
      // 1c: goto 23
      // 1f: invokestatic a/ck.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 22: athrow
      // 23: new java/lang/NullPointerException
      // 26: dup
      // 27: aconst_null
      // 28: iload 2
      // 29: pop
      // 2a: pop
      // 2b: aconst_null
      // 2c: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 2f: athrow
      // 30: invokestatic a/ck.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 33: athrow
      // 34: iinc 2 1
      // 37: goto 08
      // 3a: aload 1
      // 3b: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 3e: areturn
      // try (6 -> 14): 15 java/lang/IllegalArgumentException
      // try (10 -> 26): 26 java/lang/IllegalArgumentException
   }

   static {
      long var0 = a ^ 102865698599951L;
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
         case 0 -> 5;
         case 1 -> 53;
         case 2 -> 14;
         case 3 -> 2;
         case 4 -> 29;
         case 5 -> 34;
         case 6 -> 44;
         case 7 -> 38;
         case 8 -> 43;
         case 9 -> 6;
         case 10 -> 23;
         case 11 -> 35;
         case 12 -> 10;
         case 13 -> 1;
         case 14 -> 28;
         case 15 -> 62;
         case 16 -> 56;
         case 17 -> 17;
         case 18 -> 55;
         case 19 -> 0;
         case 20 -> 51;
         case 21 -> 39;
         case 22 -> 11;
         case 23 -> 33;
         case 24 -> 22;
         case 25 -> 47;
         case 26 -> 21;
         case 27 -> 49;
         case 28 -> 32;
         case 29 -> 15;
         case 30 -> 58;
         case 31 -> 54;
         case 32 -> 20;
         case 33 -> 3;
         case 34 -> 63;
         case 35 -> 18;
         case 36 -> 31;
         case 37 -> 27;
         case 38 -> 52;
         case 39 -> 19;
         case 40 -> 8;
         case 41 -> 40;
         case 42 -> 61;
         case 43 -> 36;
         case 44 -> 12;
         case 45 -> 57;
         case 46 -> 25;
         case 47 -> 46;
         case 48 -> 7;
         case 49 -> 37;
         case 50 -> 42;
         case 51 -> 13;
         case 52 -> 16;
         case 53 -> 45;
         case 54 -> 4;
         case 55 -> 30;
         case 56 -> 50;
         case 57 -> 26;
         case 58 -> 60;
         case 59 -> 41;
         case 60 -> 48;
         case 61 -> 59;
         case 62 -> 9;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "3\u007feF";
      b[1] = "!qX|p\u0015*~I3\r\r9y@z";
      b[2] = double.class;
      c[2] = "java/lang/Double";
      b[3] = "\u0018.Y\u0019vz\u0013!HV\u0011z\u001e*H\u00194W\u0000(Z\u0015=x\u0006\nW\u001b=f\u0006&@\u0016";
      b[4] = "vQP->";
      b[5] = "(\u0013";
      b[6] = "@K\u000fU";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = "L+#+)\u000f9\u000b($8@X\u0005#/<\u001a,";
      b[10] = "9(\u0014^\\vY";
      b[11] = "\t&@u\u001fV\u0002)Q:~X\t\"U`";
      b[12] = "0S-\f\u0006\u001d`A3A{,\n\u00191XE\u0016gD/\u0003\u0012m";
      b[13] = "HB{qm6_Fu\u000fh]\u0014\u001f{ny%S\u0011 u\u0001gM\u0016pwy CMk\u000f";
      b[14] = "$n\u0015N\u0001h%f^\u0000}~\u0018:]\u0005Lgu;\u0003P\r\u0006&=\u001aM\u00186gk\\_}";
      b[15] = "S'@\nc\fD#NtOg\u000b(E\u0014b\u0005Qg\u0011\u001d\u000fX\r)JMt\u0019M$Qt";
      b[16] = "\u001d^q\u0006K;\nZ\u007fxLP\n\\a\u0016W(K^+x\u001e3K[r\u0011@6\u0011[\u001bAD`@\tr\u001fA:@`";
      b[17] = "\u001d^>v3\u001c\u001cVu8O\u0012!\nv=~\u0013L\u000b(h?r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ck.class.getClassLoader());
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
            var12 = b(817959778624980L, 0L);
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
            var23 = b(817959778624980L, 0L);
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
            var23 = b(817959778624980L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 'd' && var8 != 232 && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("a/ck" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
