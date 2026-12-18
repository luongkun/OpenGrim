package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public class rY {
   private final Map<String, j4<eH>> P = new HashMap<>();
   private static final long a = odd.fm(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public void D(String var1, eH var2) {
      Objects.requireNonNull(var1, null);
      Objects.requireNonNull(var2, null);
      this.k(new Object[]{var1}).F(var2.Z().g(), var2);
   }

   public boolean P(String var1, int var2, int var3) {
      try {
         if (this.c(var1, var2, var3) != null) {
            return true;
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      return false;
   }

   public eH c(String param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/rY.a J
      // 03: ldc2_w 12291661913214
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 4707275731054857000
      // 0c: lload 4
      // 0e: invokedynamic ß (JJ)[Ljava/lang/String; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/rY.P Ljava/util/Map;
      // 17: aload 1
      // 18: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1d: checkcast a/j4
      // 20: astore 7
      // 22: astore 6
      // 24: aload 7
      // 26: aload 6
      // 28: ifnonnull 55
      // 2b: ifnonnull 4b
      // 2e: goto 3c
      // 31: ldc2_w 4707234479878041540
      // 34: lload 4
      // 36: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aconst_null
      // 3d: goto 58
      // 40: ldc2_w 4707234479878041540
      // 43: lload 4
      // 45: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 7
      // 4d: iload 2
      // 4e: iload 3
      // 4f: invokestatic a/M.z (II)J
      // 52: invokevirtual a/j4.o (J)Ljava/lang/Object;
      // 55: checkcast a/eH
      // 58: areturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 25): 25 a/Pl
   }

   public List<M> G(String param1, CNM param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/rY.a J
      // 03: ldc2_w 11748014349933
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4377327498719196869
      // 0b: lload 3
      // 0c: invokedynamic ß (JJ)[Ljava/lang/String; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 2
      // 12: aconst_null
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 16: pop
      // 17: astore 5
      // 19: aload 0
      // 1a: getfield a/rY.P Ljava/util/Map;
      // 1d: aload 1
      // 1e: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 23: checkcast a/j4
      // 26: astore 6
      // 28: aload 6
      // 2a: ifnonnull 3b
      // 2d: invokestatic java/util/List.of ()Ljava/util/List;
      // 30: areturn
      // 31: ldc2_w -4377369836657480233
      // 34: lload 3
      // 35: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: new java/util/ArrayList
      // 3e: dup
      // 3f: invokespecial java/util/ArrayList.<init> ()V
      // 42: astore 7
      // 44: aload 6
      // 46: invokevirtual a/j4.a ()Ljava/util/Collection;
      // 49: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 4e: astore 8
      // 50: aload 8
      // 52: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 57: ifeq a0
      // 5a: aload 8
      // 5c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 61: checkcast a/eH
      // 64: astore 9
      // 66: aload 9
      // 68: aload 2
      // 69: invokevirtual a/eH.Y (La/CNM;)Z
      // 6c: aload 5
      // 6e: ifnonnull 9a
      // 71: ifeq 9b
      // 74: goto 81
      // 77: ldc2_w -4377369836657480233
      // 7a: lload 3
      // 7b: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 7
      // 83: aload 9
      // 85: invokevirtual a/eH.Z ()La/M;
      // 88: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 8d: goto 9a
      // 90: ldc2_w -4377369836657480233
      // 93: lload 3
      // 94: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: pop
      // 9b: aload 5
      // 9d: ifnull 50
      // a0: aload 7
      // a2: areturn
      // try (18 -> 22): 22 a/Pl
      // try (41 -> 47): 48 a/Pl
      // try (46 -> 56): 57 a/Pl
   }

   public int I(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/rY.a J
      // 03: ldc2_w 114012993679813
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1375578338607815021
      // 0b: lload 2
      // 0c: invokedynamic ß (JJ)[Ljava/lang/String; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/rY.P Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: checkcast a/j4
      // 1e: astore 5
      // 20: astore 4
      // 22: aload 5
      // 24: aload 4
      // 26: ifnonnull 49
      // 29: ifnonnull 47
      // 2c: goto 39
      // 2f: ldc2_w -1375822964749942145
      // 32: lload 2
      // 33: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: bipush 0
      // 3a: goto 4c
      // 3d: ldc2_w -1375822964749942145
      // 40: lload 2
      // 41: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/rY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 5
      // 49: invokevirtual a/j4.N ()I
      // 4c: ireturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 25): 25 a/Pl
   }

   public void P(String var1) {
      this.P.remove(var1);
   }

   public void p() {
      this.P.clear();
   }

   private j4 k(Object[] var1) {
      String var2 = (String)var1[0];
      return this.P.computeIfAbsent(var2, var0 -> new j4<>());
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
         case 0 -> 23;
         case 1 -> 18;
         case 2 -> 11;
         case 3 -> 17;
         case 4 -> 56;
         case 5 -> 39;
         case 6 -> 26;
         case 7 -> 35;
         case 8 -> 22;
         case 9 -> 50;
         case 10 -> 15;
         case 11 -> 8;
         case 12 -> 57;
         case 13 -> 3;
         case 14 -> 0;
         case 15 -> 55;
         case 16 -> 53;
         case 17 -> 46;
         case 18 -> 30;
         case 19 -> 58;
         case 20 -> 60;
         case 21 -> 25;
         case 22 -> 10;
         case 23 -> 6;
         case 24 -> 12;
         case 25 -> 21;
         case 26 -> 13;
         case 27 -> 42;
         case 28 -> 36;
         case 29 -> 28;
         case 30 -> 2;
         case 31 -> 52;
         case 32 -> 61;
         case 33 -> 48;
         case 34 -> 43;
         case 35 -> 34;
         case 36 -> 45;
         case 37 -> 5;
         case 38 -> 31;
         case 39 -> 1;
         case 40 -> 51;
         case 41 -> 40;
         case 42 -> 4;
         case 43 -> 37;
         case 44 -> 62;
         case 45 -> 24;
         case 46 -> 63;
         case 47 -> 41;
         case 48 -> 7;
         case 49 -> 32;
         case 50 -> 27;
         case 51 -> 20;
         case 52 -> 14;
         case 53 -> 47;
         case 54 -> 19;
         case 55 -> 44;
         case 56 -> 38;
         case 57 -> 16;
         case 58 -> 33;
         case 59 -> 29;
         case 60 -> 54;
         case 61 -> 49;
         case 62 -> 59;
         default -> 9;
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
      b[0] = "R$W\u0007";
      b[1] = "X\fRO]\f-,Y@LCP4JGE\n8";
      b[2] = "8;A!";
      b[3] = "\bM>(";
      b[4] = "\u0016Q0\u0012O~\u001d^!].p\u0016U%\u0007";
      b[5] = "\u0005;5U@\u000f\r){C!\u0003<~(\u0017^\u0006\u0001~tTJj\u0006'rQMW\u0006{1E!";
      b[6] = "f+ R\u0012~2>r>\fE:-a\u0002R=e~$Po";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, rY.class.getClassLoader());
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
            var12 = b(300882051386570L, 0L);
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
            var23 = b(300882051386570L, 0L);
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
            var23 = b(300882051386570L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 236 && var8 != 165 && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("a/rY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
