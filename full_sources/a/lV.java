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
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.input.KeyEvent;

public class lV implements JE {
   private static final long a = odd.Co(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   @Override
   public boolean z(CP var1) {
      long var2 = a ^ 119470909913009L;
      long var4 = var2 ^ 65353744215073L;
      return o(new Object[]{var4, var1}).isDown();
   }

   @Override
   public void l(CP var1, boolean var2) {
      long var3 = a ^ 45043330664713L;
      long var5 = var3 ^ 59953307377899L;
      long var7 = var3 ^ 139841185075865L;
      Object[] var10004 = new Object[]{null, o(new Object[]{var7, var1}), var2};
      var10004[0] = var5;
      M(var10004);
   }

   @Override
   public fS P(CP param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lV.a J
      // 03: ldc2_w 2835646849875
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 93785411893443
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6900026477778299381
      // 14: lload 2
      // 15: invokedynamic b (JJ)I bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: lload 4
      // 1c: aload 1
      // 1d: bipush 2
      // 1e: anewarray 4
      // 21: dup_x1
      // 22: swap
      // 23: bipush 1
      // 24: swap
      // 25: aastore
      // 26: dup_x2
      // 27: dup_x2
      // 28: pop
      // 29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c: bipush 0
      // 2d: swap
      // 2e: aastore
      // 2f: invokestatic a/lV.o ([Ljava/lang/Object;)Lnet/minecraft/client/KeyMapping;
      // 32: checkcast net/minecraft/client/KeyMapping
      // 35: getfield net/minecraft/client/KeyMapping.key Lcom/mojang/blaze3d/platform/InputConstants$Key;
      // 38: astore 7
      // 3a: istore 6
      // 3c: aload 7
      // 3e: iload 6
      // 40: ifeq 6b
      // 43: invokevirtual com/mojang/blaze3d/platform/InputConstants$Key.getType ()Lcom/mojang/blaze3d/platform/InputConstants$Type;
      // 46: getstatic com/mojang/blaze3d/platform/InputConstants$Type.SCANCODE Lcom/mojang/blaze3d/platform/InputConstants$Type;
      // 49: if_acmpne 69
      // 4c: goto 59
      // 4f: ldc2_w -6899907786059582181
      // 52: lload 2
      // 53: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: getstatic a/fS.UNKNOWN La/fS;
      // 5c: goto 71
      // 5f: ldc2_w -6899907786059582181
      // 62: lload 2
      // 63: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 7
      // 6b: invokevirtual com/mojang/blaze3d/platform/InputConstants$Key.getValue ()I
      // 6e: invokestatic a/fS.O (I)La/fS;
      // 71: areturn
      // try (34 -> 40): 41 java/lang/MatchException
      // try (37 -> 47): 47 java/lang/MatchException
   }

   @Override
   public fS s(CP var1) {
      long var2 = a ^ 25815984325438L;
      long var4 = var2 ^ 71068404635822L;
      return fS.O(o(new Object[]{var4, var1}).getDefaultKey().getValue());
   }

   @Override
   public boolean P(CP var1, int var2, int var3) {
      long var4 = a ^ 79847241681962L;
      long var6 = var4 ^ 34388828624826L;
      return o(new Object[]{var6, var1}).matches(new KeyEvent(var2, var3, 0));
   }

   public static Set<CP> P(List<KeyMapping> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lV.a J
      // 03: ldc2_w 79633126742289
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 34863049294465
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc a/CP
      // 12: invokestatic java/util/EnumSet.noneOf (Ljava/lang/Class;)Ljava/util/EnumSet;
      // 15: astore 6
      // 17: ldc2_w -2703100597992202461
      // 1a: lload 1
      // 1b: invokedynamic b (JJ)I bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: invokestatic a/CP.values ()[La/CP;
      // 23: astore 7
      // 25: aload 7
      // 27: arraylength
      // 28: istore 8
      // 2a: istore 5
      // 2c: bipush 0
      // 2d: istore 9
      // 2f: iload 9
      // 31: iload 8
      // 33: if_icmpge 8f
      // 36: aload 7
      // 38: iload 9
      // 3a: aaload
      // 3b: astore 10
      // 3d: iload 5
      // 3f: ifne 8a
      // 42: aload 0
      // 43: lload 3
      // 44: aload 10
      // 46: bipush 2
      // 47: anewarray 4
      // 4a: dup_x1
      // 4b: swap
      // 4c: bipush 1
      // 4d: swap
      // 4e: aastore
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: invokestatic a/lV.o ([Ljava/lang/Object;)Lnet/minecraft/client/KeyMapping;
      // 5b: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 60: ifeq 87
      // 63: goto 70
      // 66: ldc2_w -2703056341358538919
      // 69: lload 1
      // 6a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 6
      // 72: aload 10
      // 74: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 79: pop
      // 7a: goto 87
      // 7d: ldc2_w -2703056341358538919
      // 80: lload 1
      // 81: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: iinc 9 1
      // 8a: iload 5
      // 8c: ifeq 2f
      // 8f: aload 6
      // 91: areturn
      // try (31 -> 53): 54 java/lang/MatchException
      // try (33 -> 62): 63 java/lang/MatchException
   }

   static void M(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast net/minecraft/client/KeyMapping
      // 12: astore 1
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast java/lang/Long
      // 19: invokevirtual java/lang/Long.longValue ()J
      // 1c: lstore 2
      // 1d: pop
      // 1e: getstatic a/lV.a J
      // 21: lload 2
      // 22: lxor
      // 23: lstore 2
      // 24: ldc2_w -6205003725076553770
      // 27: lload 2
      // 28: invokedynamic b (JJ)I bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: istore 5
      // 2f: aload 1
      // 30: iload 5
      // 32: ifeq 56
      // 35: invokevirtual net/minecraft/client/KeyMapping.isDown ()Z
      // 38: iload 4
      // 3a: if_icmpne 55
      // 3d: goto 4a
      // 40: ldc2_w -6204885066567549754
      // 43: lload 2
      // 44: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: return
      // 4b: ldc2_w -6204885066567549754
      // 4e: lload 2
      // 4f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 1
      // 56: iload 5
      // 58: lconst_1
      // 59: lload 2
      // 5a: lcmp
      // 5b: ifge 88
      // 5e: ifeq 86
      // 61: iload 4
      // 63: invokevirtual net/minecraft/client/KeyMapping.setDown (Z)V
      // 66: iload 4
      // 68: ifne e4
      // 6b: goto 78
      // 6e: ldc2_w -6204885066567549754
      // 71: lload 2
      // 72: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 1
      // 79: goto 86
      // 7c: ldc2_w -6204885066567549754
      // 7f: lload 2
      // 80: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: iload 5
      // 88: lload 2
      // 89: ldc2_w 3101282739098778022
      // 8c: lcmp
      // 8d: ifge b6
      // 90: ifeq b4
      // 93: invokevirtual net/minecraft/client/KeyMapping.isDown ()Z
      // 96: ifeq e4
      // 99: goto a6
      // 9c: ldc2_w -6204885066567549754
      // 9f: lload 2
      // a0: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: aload 1
      // a7: goto b4
      // aa: ldc2_w -6204885066567549754
      // ad: lload 2
      // ae: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: iload 5
      // b6: lload 2
      // b7: lconst_0
      // b8: lcmp
      // b9: ifle e1
      // bc: ifeq e0
      // bf: instanceof net/minecraft/client/ToggleKeyMapping
      // c2: ifeq e4
      // c5: goto d2
      // c8: ldc2_w -6204885066567549754
      // cb: lload 2
      // cc: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: athrow
      // d2: aload 1
      // d3: goto e0
      // d6: ldc2_w -6204885066567549754
      // d9: lload 2
      // da: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: athrow
      // e0: bipush 1
      // e1: invokevirtual net/minecraft/client/KeyMapping.setDown (Z)V
      // e4: return
      // try (27 -> 33): 34 java/lang/MatchException
      // try (30 -> 39): 39 java/lang/MatchException
      // try (44 -> 54): 55 java/lang/MatchException
      // try (50 -> 60): 61 java/lang/MatchException
      // try (65 -> 73): 74 java/lang/MatchException
      // try (71 -> 79): 80 java/lang/MatchException
      // try (84 -> 92): 93 java/lang/MatchException
      // try (90 -> 98): 99 java/lang/MatchException
   }

   static KeyMapping o(Object[] var0) {
      CP var3 = (CP)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      Options var4 = V3.p.options;

      try {
         switch (CJc.B[var3.ordinal()]) {
            case 1:
               return var4.keyUp;
            case 2:
               return var4.keyDown;
            case 3:
               return var4.keyLeft;
            case 4:
               return var4.keyRight;
            case 5:
               return var4.keyJump;
            case 6:
               return var4.keyShift;
            case 7:
               return var4.keySprint;
            case 8:
               return var4.keyAttack;
            case 9:
               return var4.keyUse;
            case 10:
               return var4.keyPickItem;
            case 11:
               return var4.keyDrop;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
               return var4.keyHotbarSlots[var3.ordinal() - CP.HOTBAR_1.ordinal()];
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var5) {
         throw a<"b">(var5, 1986536317745548980L, var1);
      }
   }

   static {
      a();
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 63;
         case 1 -> 55;
         case 2 -> 8;
         case 3 -> 58;
         case 4 -> 14;
         case 5 -> 25;
         case 6 -> 32;
         case 7 -> 17;
         case 8 -> 37;
         case 9 -> 20;
         case 10 -> 47;
         case 11 -> 40;
         case 12 -> 39;
         case 13 -> 2;
         case 14 -> 59;
         case 15 -> 6;
         case 16 -> 48;
         case 17 -> 43;
         case 18 -> 29;
         case 19 -> 33;
         case 20 -> 62;
         case 21 -> 24;
         case 22 -> 30;
         case 23 -> 36;
         case 24 -> 26;
         case 25 -> 9;
         case 26 -> 1;
         case 27 -> 57;
         case 28 -> 7;
         case 29 -> 27;
         case 30 -> 21;
         case 31 -> 28;
         case 32 -> 49;
         case 33 -> 0;
         case 34 -> 50;
         case 35 -> 34;
         case 36 -> 56;
         case 37 -> 22;
         case 38 -> 45;
         case 39 -> 4;
         case 40 -> 15;
         case 41 -> 5;
         case 42 -> 46;
         case 43 -> 18;
         case 44 -> 12;
         case 45 -> 42;
         case 46 -> 38;
         case 47 -> 54;
         case 48 -> 23;
         case 49 -> 16;
         case 50 -> 52;
         case 51 -> 41;
         case 52 -> 13;
         case 53 -> 44;
         case 54 -> 19;
         case 55 -> 11;
         case 56 -> 61;
         case 57 -> 10;
         case 58 -> 60;
         case 59 -> 51;
         case 60 -> 35;
         case 61 -> 31;
         case 62 -> 3;
         default -> 53;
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
      b[0] = "^h\u001bb";
      b[1] = "\u0014\u0019\r, >\u001f\u0016\u001ccC3\n\u001b\u0013\bv1\u001b\b\u000f$a<";
      b[2] = "0C0\f";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "#IU\u000f;T(FD@ZZ#M@\u001a";
      b[5] = "nqG&#&,.\n9_NTrJed{9%\u0015?4\u0017";
      b[6] = "s\f\u0019/\u0014\r1ST0hLI\u000f\u0014lSP$XK6\u0003<";
      b[7] = "{\u001b)H8M#\u0006b*`s{A)W4\n|\u001a%\u0010\tJzHe\u0017pM!D\"*";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lV.class.getClassLoader());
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
            var12 = b(302071060304326L, 0L);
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
            var23 = b(302071060304326L, 0L);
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
            var23 = b(302071060304326L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 196 && var8 != 249 && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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
         throw new RuntimeException("a/lV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
