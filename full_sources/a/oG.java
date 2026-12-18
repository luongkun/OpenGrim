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
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.jspecify.annotations.Nullable;

public class oG implements WV {
   private static final long a = odd.Lo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   @Override
   public BI Q(CEs var1, M3 var2, Pg var3, lz var4) {
      return new bn(new BlockPlaceContext(su.H(var1), tj.I(var2), zd.U(var3), PI.L(var4)));
   }

   @Override
   public BI R(CEs var1, lz var2, Pg var3, yX var4, boolean var5) {
      return new bn(new nA(su.H(var1), PI.L(var2), zd.U(var3), var4, var5));
   }

   @Override
   public @Nullable BI b(CNH var1, BI var2) {
      long var3 = a ^ 79299681626532L;
      long var5 = var3 ^ 76169778914706L;
      BlockPlaceContext var7 = w(new Object[]{var1, var5}).updatePlacementContext(m(var2));

      try {
         if (var7 == null) {
            return null;
         }
      } catch (IllegalArgumentException var8) {
         throw a<"î">(var8, -4910435782883785699L, var3);
      }

      return new bn(var7);
   }

   @Override
   public @Nullable i9 o(CNH param1, BI param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oG.a J
      // 03: ldc2_w 35578974818829
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 49487382847035
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -4579287242791857817
      // 14: lload 3
      // 15: invokedynamic î (JJ)I bsm=a/oG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 1
      // 1b: lload 5
      // 1d: bipush 2
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 1
      // 28: swap
      // 29: aastore
      // 2a: dup_x1
      // 2b: swap
      // 2c: bipush 0
      // 2d: swap
      // 2e: aastore
      // 2f: invokestatic a/oG.w ([Ljava/lang/Object;)Lnet/minecraft/world/item/BlockItem;
      // 32: checkcast net/minecraft/world/item/BlockItem
      // 35: aload 2
      // 36: invokestatic a/oG.m (La/BI;)Lnet/minecraft/world/item/context/BlockPlaceContext;
      // 39: invokevirtual net/minecraft/world/item/BlockItem.getPlacementState (Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/level/block/state/BlockState;
      // 3c: astore 8
      // 3e: istore 7
      // 40: aload 8
      // 42: iload 7
      // 44: ifeq 67
      // 47: ifnonnull 65
      // 4a: goto 57
      // 4d: ldc2_w -4579095495038386252
      // 50: lload 3
      // 51: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aconst_null
      // 58: goto 6a
      // 5b: ldc2_w -4579095495038386252
      // 5e: lload 3
      // 5f: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 8
      // 67: invokestatic a/FJ.I (Lnet/minecraft/world/level/block/state/BlockState;)La/i9;
      // 6a: areturn
      // try (36 -> 40): 41 java/lang/IllegalArgumentException
      // try (39 -> 47): 47 java/lang/IllegalArgumentException
   }

   @Override
   public boolean T(i9 var1, BI var2) {
      return FJ.K(var1).canBeReplaced(m(var2));
   }

   @Override
   public i9 u(Pg var1, i9 var2) {
      return FJ.I(((BlockItemStateProperties)zd.U(var1).getOrDefault(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY)).apply(FJ.K(var2)));
   }

   public static BlockPlaceContext m(BI var0) {
      return ((bn)var0).eM();
   }

   private static BlockItem w(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast a/CNH
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/oG.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -3731266435103843606
      // 1c: lload 1
      // 1d: invokedynamic î (JJ)I bsm=a/oG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 3
      // 23: invokestatic a/CuZ.g (La/CNH;)Lnet/minecraft/world/item/Item;
      // 26: astore 6
      // 28: istore 4
      // 2a: aload 6
      // 2c: iload 4
      // 2e: ifne 53
      // 31: instanceof net/minecraft/world/item/BlockItem
      // 34: ifeq 5d
      // 37: goto 44
      // 3a: ldc2_w -3731355722856385552
      // 3d: lload 1
      // 3e: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 6
      // 46: goto 53
      // 49: ldc2_w -3731355722856385552
      // 4c: lload 1
      // 4d: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: checkcast net/minecraft/world/item/BlockItem
      // 56: astore 5
      // 58: iload 4
      // 5a: ifeq 75
      // 5d: new java/lang/IllegalArgumentException
      // 60: dup
      // 61: aload 3
      // 62: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 65: pop
      // 66: aconst_null
      // 67: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 6a: athrow
      // 6b: ldc2_w -3731355722856385552
      // 6e: lload 1
      // 6f: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 5
      // 77: areturn
      // try (24 -> 29): 30 java/lang/IllegalArgumentException
      // try (27 -> 35): 36 java/lang/IllegalArgumentException
      // try (42 -> 52): 52 java/lang/IllegalArgumentException
   }

   static {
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
         case 0 -> 14;
         case 1 -> 24;
         case 2 -> 10;
         case 3 -> 48;
         case 4 -> 32;
         case 5 -> 51;
         case 6 -> 53;
         case 7 -> 26;
         case 8 -> 56;
         case 9 -> 62;
         case 10 -> 55;
         case 11 -> 12;
         case 12 -> 11;
         case 13 -> 52;
         case 14 -> 18;
         case 15 -> 44;
         case 16 -> 25;
         case 17 -> 38;
         case 18 -> 1;
         case 19 -> 49;
         case 20 -> 36;
         case 21 -> 23;
         case 22 -> 33;
         case 23 -> 45;
         case 24 -> 29;
         case 25 -> 39;
         case 26 -> 60;
         case 27 -> 7;
         case 28 -> 16;
         case 29 -> 43;
         case 30 -> 35;
         case 31 -> 46;
         case 32 -> 21;
         case 33 -> 13;
         case 34 -> 6;
         case 35 -> 4;
         case 36 -> 50;
         case 37 -> 2;
         case 38 -> 41;
         case 39 -> 42;
         case 40 -> 15;
         case 41 -> 3;
         case 42 -> 59;
         case 43 -> 27;
         case 44 -> 9;
         case 45 -> 58;
         case 46 -> 8;
         case 47 -> 31;
         case 48 -> 17;
         case 49 -> 22;
         case 50 -> 47;
         case 51 -> 20;
         case 52 -> 37;
         case 53 -> 61;
         case 54 -> 40;
         case 55 -> 30;
         case 56 -> 28;
         case 57 -> 5;
         case 58 -> 54;
         case 59 -> 0;
         case 60 -> 63;
         case 61 -> 34;
         case 62 -> 57;
         default -> 19;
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
      b[0] = "g t~";
      b[1] = "s#'C<Dx,6\f[Du'6C~ik%$OwFm\u0007)AwXm+>L";
      b[2] = "7r*5";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "h\u000f81o\u0013c\u0000)~\u000e\u001dh\u000b-$";
      b[5] = "\\6\u000fd\u000eA\u0014-N)v ekD~L\u0007\u0003;\u0017~\u001ay";
      b[6] = ".L%\u001d\u000bK\"\ryz\u000b92^#\u001bR^r]$z\u001f[q]-\u001d_Xv<";
      b[7] = "\u0004W7[]lLLv\u0016%$=\n|A\u001f*[Z/AIT";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, oG.class.getClassLoader());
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
            var12 = b(349033459562155L, 0L);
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
            var23 = b(349033459562155L, 0L);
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
            var23 = b(349033459562155L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != 225 && var8 != 227 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 224) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/oG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
