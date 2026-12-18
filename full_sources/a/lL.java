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
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.resources.Identifier;

public class lL {
   private final Map<Fd, MP> J;
   private static final long a = odd.dd(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public lL(List<MP> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lL.a J
      // 03: ldc2_w 102198094415752
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6288767826787536109
      // 0b: lload 2
      // 0c: invokedynamic å (JJ)[La/AY; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: aload 0
      // 16: new java/util/EnumMap
      // 19: dup
      // 1a: ldc a/Fd
      // 1c: invokespecial java/util/EnumMap.<init> (Ljava/lang/Class;)V
      // 1f: putfield a/lL.J Ljava/util/Map;
      // 22: aload 1
      // 23: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 28: astore 5
      // 2a: astore 4
      // 2c: aload 5
      // 2e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 33: ifeq 9a
      // 36: aload 5
      // 38: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3d: checkcast a/MP
      // 40: astore 6
      // 42: aload 6
      // 44: aload 4
      // 46: ifnull 5b
      // 49: ifnull 95
      // 4c: goto 59
      // 4f: ldc2_w 6289070837491739736
      // 52: lload 2
      // 53: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 6
      // 5b: aload 4
      // 5d: ifnull 94
      // 60: invokeinterface a/MP.I ()La/Fd; 1
      // 65: ifnull 95
      // 68: goto 75
      // 6b: ldc2_w 6289070837491739736
      // 6e: lload 2
      // 6f: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 0
      // 76: getfield a/lL.J Ljava/util/Map;
      // 79: aload 6
      // 7b: invokeinterface a/MP.I ()La/Fd; 1
      // 80: aload 6
      // 82: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 87: goto 94
      // 8a: ldc2_w 6289070837491739736
      // 8d: lload 2
      // 8e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: pop
      // 95: aload 4
      // 97: ifnonnull 2c
      // 9a: ldc2_w 6289179121707953510
      // 9d: lload 2
      // 9e: invokedynamic å (JJ)Z bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: ifne c0
      // a6: bipush 5
      // a7: anewarray 85
      // aa: ldc2_w 6289234494658591265
      // ad: lload 2
      // ae: invokedynamic å (Ljava/lang/Object;JJ)V bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: goto c0
      // b6: ldc2_w 6289070837491739736
      // b9: lload 2
      // ba: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: return
      // try (26 -> 30): 31 a/Pl
      // try (36 -> 40): 41 a/Pl
      // try (38 -> 51): 52 a/Pl
      // try (59 -> 68): 69 a/Pl
   }

   public MP i(Fd param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lL.a J
      // 03: ldc2_w 8450374689572
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -870766644268750783
      // 0b: lload 2
      // 0c: invokedynamic å (JJ)[La/AY; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 41
      // 19: ifnonnull 37
      // 1c: goto 29
      // 1f: ldc2_w -870567166435456780
      // 22: lload 2
      // 23: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aconst_null
      // 2a: goto 44
      // 2d: ldc2_w -870567166435456780
      // 30: lload 2
      // 31: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: getfield a/lL.J Ljava/util/Map;
      // 3b: aload 1
      // 3c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 41: checkcast a/MP
      // 44: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public void P(dD param1, Identifier param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lL.a J
      // 03: ldc2_w 98808334906536
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -1988844823393779763
      // 0c: lload 4
      // 0e: invokedynamic å (JJ)[La/AY; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/lL.J Ljava/util/Map;
      // 17: getstatic a/Fd.b La/Fd;
      // 1a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1f: checkcast a/MP
      // 22: astore 7
      // 24: astore 6
      // 26: aload 7
      // 28: aload 6
      // 2a: ifnull 51
      // 2d: instanceof a/pf
      // 30: ifeq 5e
      // 33: goto 41
      // 36: ldc2_w -1988548467746136200
      // 39: lload 4
      // 3b: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 7
      // 43: goto 51
      // 46: ldc2_w -1988548467746136200
      // 49: lload 4
      // 4b: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/lL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: checkcast a/pf
      // 54: astore 8
      // 56: aload 8
      // 58: aload 1
      // 59: aload 2
      // 5a: iload 3
      // 5b: invokevirtual a/pf.Z (La/dD;Lnet/minecraft/resources/Identifier;Z)V
      // 5e: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 25): 26 a/Pl
   }

   public static lL K(EntityModelSet var0, EquipmentAssetManager var1) {
      return new lL(List.of(new pf(var0, var1), new Rj()));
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
         case 0 -> 16;
         case 1 -> 63;
         case 2 -> 36;
         case 3 -> 52;
         case 4 -> 13;
         case 5 -> 19;
         case 6 -> 54;
         case 7 -> 47;
         case 8 -> 24;
         case 9 -> 28;
         case 10 -> 25;
         case 11 -> 56;
         case 12 -> 46;
         case 13 -> 15;
         case 14 -> 10;
         case 15 -> 3;
         case 16 -> 48;
         case 17 -> 34;
         case 18 -> 50;
         case 19 -> 17;
         case 20 -> 49;
         case 21 -> 4;
         case 22 -> 9;
         case 23 -> 29;
         case 24 -> 55;
         case 25 -> 26;
         case 26 -> 35;
         case 27 -> 42;
         case 28 -> 18;
         case 29 -> 44;
         case 30 -> 12;
         case 31 -> 11;
         case 32 -> 43;
         case 33 -> 32;
         case 34 -> 59;
         case 35 -> 39;
         case 36 -> 6;
         case 37 -> 61;
         case 38 -> 14;
         case 39 -> 45;
         case 40 -> 5;
         case 41 -> 31;
         case 42 -> 21;
         case 43 -> 60;
         case 44 -> 7;
         case 45 -> 20;
         case 46 -> 22;
         case 47 -> 8;
         case 48 -> 2;
         case 49 -> 51;
         case 50 -> 57;
         case 51 -> 62;
         case 52 -> 38;
         case 53 -> 58;
         case 54 -> 23;
         case 55 -> 41;
         case 56 -> 40;
         case 57 -> 0;
         case 58 -> 53;
         case 59 -> 27;
         case 60 -> 33;
         case 61 -> 37;
         case 62 -> 30;
         default -> 1;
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
      b[0] = "f_>\u0013";
      b[1] = "i1o\u0007\u0018K\t";
      b[2] = "%X20";
      b[3] = "N\u001dRu";
      b[4] = "%rlT\tmE";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "_%OV";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "\n\u0007hfaY\u0001\by)\u0000W\n\u0003}s";
      b[9] = "hcLN.\u0004k\"OYN\fQ)@K)\u000e:uCRvek~QP%\u000e7}H\u000fN";
      b[10] = "G(\u0012\u0000Vs\u001c&\u001c\u0015g_{$\u0001\u0007Yg\u0019z\u0003[\\\u0016";
      b[11] = "j\u0017^'HBoNoc9\tqW_w_\u000ej]\u0011\u001c\u0005\u000bd\u0011\u0000g\u0000\brVo";
      b[12] = "J\u0016V_Q`OOg$ +QVW\u000fF,J\\\u0019d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lL.class.getClassLoader());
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
            var12 = b(566830016360389L, 0L);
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
            var23 = b(566830016360389L, 0L);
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
            var23 = b(566830016360389L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 't' && var8 != 'V' && var8 != 250) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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
         throw new RuntimeException("a/lL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
