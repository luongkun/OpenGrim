package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class JY {
   public static final JY L = new JY(Set.of());
   private final Set<Xp> E;
   private final Map<CND, List<Xp>> Y = new IdentityHashMap<>();
   private static final long a = odd.tD(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public JY(Collection<CND> var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (CND var4 : var1) {
         List var5 = Xp.m(var4);
         this.Y.put(var4, var5);
         var2.addAll(var5);
      }

      this.E = Collections.unmodifiableSet(var2);
   }

   public Set<Xp> Q() {
      return this.E;
   }

   public List<Xp> t(CND var1) {
      return this.Y.getOrDefault(var1, List.of());
   }

   public boolean I(Xp var1) {
      return this.E.contains(var1);
   }

   public @Nullable Xp z(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/JY.a J
      // 03: ldc2_w 107341393125875
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7917412176109109839
      // 0b: lload 2
      // 0c: invokedynamic Q (JJ)I bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/JY.E Ljava/util/Set;
      // 15: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 5
      // 1c: istore 4
      // 1e: aload 5
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 67
      // 28: aload 5
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/Xp
      // 32: astore 6
      // 34: aload 6
      // 36: iload 4
      // 38: ifne 61
      // 3b: invokevirtual a/Xp.d ()Ljava/lang/String;
      // 3e: aload 1
      // 3f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 42: ifeq 62
      // 45: goto 52
      // 48: ldc2_w -7917492160161578051
      // 4b: lload 2
      // 4c: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 6
      // 54: goto 61
      // 57: ldc2_w -7917492160161578051
      // 5a: lload 2
      // 5b: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: areturn
      // 62: iload 4
      // 64: ifeq 1e
      // 67: aconst_null
      // 68: areturn
      // try (19 -> 26): 27 a/Pl
      // try (22 -> 32): 33 a/Pl
   }

   public @Nullable Xp b(SI param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/JY.a J
      // 03: ldc2_w 128055340899965
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1328097597161110977
      // 0b: lload 2
      // 0c: invokedynamic Q (JJ)I bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/JY.Y Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface a/SI.c ()La/CND; 1
      // 1b: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 20: checkcast java/util/List
      // 23: astore 5
      // 25: istore 4
      // 27: aload 5
      // 29: iload 4
      // 2b: ifne 4c
      // 2e: ifnonnull 4a
      // 31: goto 3e
      // 34: ldc2_w -1328140762874807245
      // 37: lload 2
      // 38: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aconst_null
      // 3f: areturn
      // 40: ldc2_w -1328140762874807245
      // 43: lload 2
      // 44: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 5
      // 4c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 51: astore 6
      // 53: aload 6
      // 55: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5a: ifeq 99
      // 5d: aload 6
      // 5f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 64: checkcast a/Xp
      // 67: astore 7
      // 69: aload 7
      // 6b: iload 4
      // 6d: ifne 93
      // 70: aload 1
      // 71: invokevirtual a/Xp.B (La/SI;)Z
      // 74: ifeq 94
      // 77: goto 84
      // 7a: ldc2_w -1328140762874807245
      // 7d: lload 2
      // 7e: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 7
      // 86: goto 93
      // 89: ldc2_w -1328140762874807245
      // 8c: lload 2
      // 8d: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/JY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: areturn
      // 94: iload 4
      // 96: ifeq 53
      // 99: aconst_null
      // 9a: areturn
      // try (15 -> 19): 20 a/Pl
      // try (18 -> 26): 26 a/Pl
      // try (40 -> 46): 47 a/Pl
      // try (43 -> 52): 53 a/Pl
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
         case 0 -> 24;
         case 1 -> 37;
         case 2 -> 17;
         case 3 -> 58;
         case 4 -> 28;
         case 5 -> 48;
         case 6 -> 44;
         case 7 -> 59;
         case 8 -> 41;
         case 9 -> 46;
         case 10 -> 36;
         case 11 -> 31;
         case 12 -> 49;
         case 13 -> 55;
         case 14 -> 6;
         case 15 -> 21;
         case 16 -> 26;
         case 17 -> 8;
         case 18 -> 15;
         case 19 -> 62;
         case 20 -> 4;
         case 21 -> 33;
         case 22 -> 61;
         case 23 -> 9;
         case 24 -> 32;
         case 25 -> 34;
         case 26 -> 40;
         case 27 -> 11;
         case 28 -> 14;
         case 29 -> 35;
         case 30 -> 42;
         case 31 -> 52;
         case 32 -> 50;
         case 33 -> 38;
         case 34 -> 39;
         case 35 -> 57;
         case 36 -> 10;
         case 37 -> 30;
         case 38 -> 29;
         case 39 -> 56;
         case 40 -> 13;
         case 41 -> 20;
         case 42 -> 3;
         case 43 -> 2;
         case 44 -> 27;
         case 45 -> 23;
         case 46 -> 0;
         case 47 -> 43;
         case 48 -> 45;
         case 49 -> 22;
         case 50 -> 7;
         case 51 -> 1;
         case 52 -> 51;
         case 53 -> 12;
         case 54 -> 54;
         case 55 -> 53;
         case 56 -> 60;
         case 57 -> 19;
         case 58 -> 18;
         case 59 -> 63;
         case 60 -> 25;
         case 61 -> 47;
         case 62 -> 5;
         default -> 16;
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
      b[0] = "\u0015`\u0005E";
      b[1] = "\u0002K\u0004\u0012";
      b[2] = "\u0011l\u0018g";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "ES\u001a=I;N\\\u000br(5EW\u000f(";
      b[5] = "Y\u00001\u0015jl\t\u001c6z~\u0017^Uv\u0013mr\f\u00112\b\u0017.\\W&\u0000r|\u0018\u0013=z";
      b[6] = "\u0005*z[\fjZ+?D0N<m?\u001dLy\u00021f\u0019[\u0000";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, JY.class.getClassLoader());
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
            var12 = b(328330419111419L, 0L);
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
            var23 = b(328330419111419L, 0L);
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
            var23 = b(328330419111419L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 'z' && var8 != 'L' && var8 != 205) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("a/JY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
