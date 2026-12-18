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
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;

public class sw {
   public static final sw M = new sw(Set.of());
   private final Set<jW> P;
   private final Map<String, jW> I;
   private final Map<CNH, jW> W;
   private static final long a = odd.xD(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public sw(Collection<jW> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial java/lang/Object.<init> ()V
      // 04: aload 0
      // 05: new java/util/LinkedHashMap
      // 08: dup
      // 09: invokespecial java/util/LinkedHashMap.<init> ()V
      // 0c: putfield a/sw.I Ljava/util/Map;
      // 0f: aload 0
      // 10: new java/util/IdentityHashMap
      // 13: dup
      // 14: invokespecial java/util/IdentityHashMap.<init> ()V
      // 17: putfield a/sw.W Ljava/util/Map;
      // 1a: aload 0
      // 1b: new java/util/LinkedHashSet
      // 1e: dup
      // 1f: aload 1
      // 20: invokespecial java/util/LinkedHashSet.<init> (Ljava/util/Collection;)V
      // 23: invokestatic java/util/Collections.unmodifiableSet (Ljava/util/Set;)Ljava/util/Set;
      // 26: putfield a/sw.P Ljava/util/Set;
      // 29: aload 0
      // 2a: getfield a/sw.P Ljava/util/Set;
      // 2d: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 32: astore 2
      // 33: aload 2
      // 34: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 39: ifeq 91
      // 3c: aload 2
      // 3d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 42: checkcast a/jW
      // 45: astore 3
      // 46: aload 0
      // 47: getfield a/sw.I Ljava/util/Map;
      // 4a: aload 3
      // 4b: invokevirtual a/jW.N ()Ljava/lang/String;
      // 4e: aload 3
      // 4f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 54: pop
      // 55: aload 3
      // 56: invokevirtual a/jW.Rt ()La/CN1;
      // 59: ifnonnull 8e
      // 5c: aload 3
      // 5d: invokevirtual a/jW.Pp ()La/CND;
      // 60: ifnonnull 8e
      // 63: goto 6a
      // 66: invokestatic a/sw.a (La/Pl;)La/Pl;
      // 69: athrow
      // 6a: aload 3
      // 6b: invokevirtual a/jW.Ak ()La/CNM;
      // 6e: ifnonnull 8e
      // 71: goto 78
      // 74: invokestatic a/sw.a (La/Pl;)La/Pl;
      // 77: athrow
      // 78: aload 0
      // 79: getfield a/sw.W Ljava/util/Map;
      // 7c: aload 3
      // 7d: invokevirtual a/jW.oT ()La/CNH;
      // 80: aload 3
      // 81: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 86: pop
      // 87: goto 8e
      // 8a: invokestatic a/sw.a (La/Pl;)La/Pl;
      // 8d: athrow
      // 8e: goto 33
      // 91: return
      // try (30 -> 43): 44 a/Pl
      // try (40 -> 49): 50 a/Pl
      // try (46 -> 59): 60 a/Pl
   }

   public Set<jW> R() {
      return this.P;
   }

   public boolean m(jW var1) {
      return this.P.contains(var1);
   }

   public jW n(String var1) {
      return this.I.get(var1);
   }

   public jW m(CNH var1) {
      return this.W.get(var1);
   }

   public jW B(jW param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sw.a J
      // 03: ldc2_w 26747089895249
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 91191805523783926
      // 0b: lload 2
      // 0c: invokedynamic Ó (JJ)I bsm=a/sw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: ifnonnull 23
      // 17: aconst_null
      // 18: areturn
      // 19: ldc2_w 91060784985744680
      // 1c: lload 2
      // 1d: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/sw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: athrow
      // 23: aload 0
      // 24: iload 4
      // 26: ifne 5d
      // 29: getfield a/sw.P Ljava/util/Set;
      // 2c: aload 1
      // 2d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 32: ifeq 50
      // 35: goto 42
      // 38: ldc2_w 91060784985744680
      // 3b: lload 2
      // 3c: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/sw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 1
      // 43: goto 60
      // 46: ldc2_w 91060784985744680
      // 49: lload 2
      // 4a: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/sw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/sw.I Ljava/util/Map;
      // 54: aload 1
      // 55: invokevirtual a/jW.N ()Ljava/lang/String;
      // 58: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 5d: checkcast a/jW
      // 60: areturn
      // try (8 -> 12): 12 a/Pl
      // try (16 -> 23): 24 a/Pl
      // try (19 -> 30): 30 a/Pl
   }

   public jW t() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sw.a J
      // 03: ldc2_w 16568093118756
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5821376684496803146
      // 0b: lload 1
      // 0c: invokedynamic Ó (JJ)I bsm=a/sw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 4b
      // 17: getfield a/sw.P Ljava/util/Set;
      // 1a: invokeinterface java/util/Set.isEmpty ()Z 1
      // 1f: ifeq 3d
      // 22: goto 2f
      // 25: ldc2_w -5821302675453539491
      // 28: lload 1
      // 29: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/sw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aconst_null
      // 30: goto 4e
      // 33: ldc2_w -5821302675453539491
      // 36: lload 1
      // 37: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/sw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/sw.P Ljava/util/Set;
      // 41: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 46: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b: checkcast a/jW
      // 4e: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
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
         case 0 -> 42;
         case 1 -> 53;
         case 2 -> 56;
         case 3 -> 34;
         case 4 -> 35;
         case 5 -> 49;
         case 6 -> 60;
         case 7 -> 24;
         case 8 -> 0;
         case 9 -> 19;
         case 10 -> 43;
         case 11 -> 39;
         case 12 -> 40;
         case 13 -> 10;
         case 14 -> 3;
         case 15 -> 46;
         case 16 -> 38;
         case 17 -> 15;
         case 18 -> 50;
         case 19 -> 30;
         case 20 -> 13;
         case 21 -> 18;
         case 22 -> 59;
         case 23 -> 27;
         case 24 -> 63;
         case 25 -> 11;
         case 26 -> 51;
         case 27 -> 4;
         case 28 -> 32;
         case 29 -> 58;
         case 30 -> 54;
         case 31 -> 22;
         case 32 -> 57;
         case 33 -> 6;
         case 34 -> 45;
         case 35 -> 29;
         case 36 -> 36;
         case 37 -> 2;
         case 38 -> 25;
         case 39 -> 47;
         case 40 -> 62;
         case 41 -> 9;
         case 42 -> 52;
         case 43 -> 44;
         case 44 -> 1;
         case 45 -> 14;
         case 46 -> 48;
         case 47 -> 33;
         case 48 -> 12;
         case 49 -> 17;
         case 50 -> 23;
         case 51 -> 20;
         case 52 -> 26;
         case 53 -> 7;
         case 54 -> 37;
         case 55 -> 55;
         case 56 -> 5;
         case 57 -> 28;
         case 58 -> 16;
         case 59 -> 21;
         case 60 -> 41;
         case 61 -> 31;
         case 62 -> 61;
         default -> 8;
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
      b[0] = "6|<`";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "\u0001jvX";
      b[3] = "\u0013C8c";
      b[4] = "\u0010fO81^\u001bi^wPP\u0010bZ-";
      b[5] = "KZW\u001f?\u0010\u001b\u0006VtquT\u0004\r\u001a}\u0016@Z\rt";
      b[6] = "B\u0004T\nf\u0007\u0007\u0018\u0013\n\u001cW{NN[sTDLLN&>A\u0015@[v\u0001C\u0017U\u000e\u001c";
      b[7] = "\u0000\u0019n:qwPEoQ\u001f\u0012\u001fG4?3q\u000b\u00194Q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, sw.class.getClassLoader());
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
            var12 = b(312888270805962L, 0L);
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
            var23 = b(312888270805962L, 0L);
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
            var23 = b(312888270805962L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 216 && var8 != 'b' && var8 != 199 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/sw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
