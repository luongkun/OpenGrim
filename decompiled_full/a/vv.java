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
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;

public class vv implements sP {
   static final lI<jg, GameType> F;
   private static final lI<tW, ContainerInput> w;
   private static final long a = odd.wo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static tW R(ContainerInput var0) {
      return (tW)w.R(new Object[]{var0});
   }

   public static FP H(InteractionResult param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vv.a J
      // 03: ldc2_w 8671197151841
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: dup
      // 0a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0d: pop
      // 0e: astore 4
      // 10: ldc2_w 42254559827759646
      // 13: lload 1
      // 14: invokedynamic À (JJ)I bsm=a/vv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: bipush 0
      // 1a: istore 5
      // 1c: istore 3
      // 1d: aload 4
      // 1f: iload 3
      // 20: ifeq d6
      // 23: iload 5
      // 25: invokedynamic typeSwitch (Lnet/minecraft/world/InteractionResult;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ net/minecraft/world/InteractionResult$Success, net/minecraft/world/InteractionResult$Fail, net/minecraft/world/InteractionResult$Pass, net/minecraft/world/InteractionResult$TryEmptyHandInteraction ]
      // 2a: tableswitch 40 0 3 60 144 157 170
      // 48: ldc2_w 42497270606934764
      // 4b: lload 1
      // 4c: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/vv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: new java/lang/MatchException
      // 55: dup
      // 56: aconst_null
      // 57: aconst_null
      // 58: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 5b: athrow
      // 5c: ldc2_w 42497270606934764
      // 5f: lload 1
      // 60: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/vv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 4
      // 68: checkcast net/minecraft/world/InteractionResult$Success
      // 6b: astore 6
      // 6d: getstatic a/ob.s [I
      // 70: aload 6
      // 72: invokevirtual net/minecraft/world/InteractionResult$Success.swingSource ()Lnet/minecraft/world/InteractionResult$SwingSource;
      // 75: invokevirtual net/minecraft/world/InteractionResult$SwingSource.ordinal ()I
      // 78: iaload
      // 79: tableswitch 27 1 3 47 53 59
      // 94: new java/lang/MatchException
      // 97: dup
      // 98: aconst_null
      // 99: aconst_null
      // 9a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 9d: athrow
      // 9e: ldc2_w 42497270606934764
      // a1: lload 1
      // a2: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/vv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: getstatic a/FP.B La/FP;
      // ab: goto de
      // ae: getstatic a/FP.H La/FP;
      // b1: goto de
      // b4: getstatic a/FP.z La/FP;
      // b7: goto de
      // ba: aload 4
      // bc: checkcast net/minecraft/world/InteractionResult$Fail
      // bf: astore 7
      // c1: getstatic a/FP.C La/FP;
      // c4: goto de
      // c7: aload 4
      // c9: checkcast net/minecraft/world/InteractionResult$Pass
      // cc: astore 8
      // ce: getstatic a/FP.O La/FP;
      // d1: goto de
      // d4: aload 4
      // d6: checkcast net/minecraft/world/InteractionResult$TryEmptyHandInteraction
      // d9: astore 9
      // db: getstatic a/FP.i La/FP;
      // de: areturn
      // try (15 -> 21): 21 java/lang/MatchException
      // try (18 -> 31): 31 java/lang/MatchException
      // try (38 -> 50): 50 java/lang/MatchException
   }

   public static HN T(UseOnContext var0) {
      return new HN(su.K(var0.getPlayer()), tj.J(var0.getHand()), new zd(var0.getItemInHand()), PI.Q(var0.getHitResult()));
   }

   @Override
   public void B(SI var1) {
      w(new Object[0]).attack(V3.p.player, su.b(var1));
   }

   @Override
   public void w(Pg var1) {
      w(new Object[0]).piercingAttack((PiercingWeapon)zd.U(var1).get(DataComponents.PIERCING_WEAPON));
   }

   @Override
   public boolean B(wX var1, iq var2) {
      return w(new Object[0]).startDestroyBlock(pi.u(var1), pi.D(var2));
   }

   @Override
   public boolean v(wX var1, iq var2) {
      return w(new Object[0]).continueDestroyBlock(pi.u(var1), pi.D(var2));
   }

   @Override
   public boolean U(wX var1) {
      return w(new Object[0]).destroyBlock(pi.u(var1));
   }

   @Override
   public boolean s() {
      return w(new Object[0]).isDestroying();
   }

   @Override
   public float T() {
      return S(new Object[0]).destroyProgress;
   }

   @Override
   public int F() {
      return S(new Object[0]).destroyDelay;
   }

   @Override
   public void p(int var1) {
      S(new Object[0]).destroyDelay = var1;
   }

   @Override
   public void c() {
      S(new Object[0]).ensureHasSentCarriedItem();
   }

   @Override
   public jg O() {
      return (jg)F.R(new Object[]{w(new Object[0]).getPlayerMode()});
   }

   @Override
   public void c(int var1, int var2, int var3, tW var4) {
      w(new Object[0]).handleContainerInput(var1, var2, var3, (ContainerInput)w.P(new Object[]{var4}), V3.p.player);
   }

   @Override
   public void h(Pg var1, int var2) {
      w(new Object[0]).handleCreativeModeItemAdd(zd.U(var1), var2);
   }

   @Override
   public FP I(M3 var1) {
      return H(w(new Object[0]).useItem(V3.p.player, tj.I(var1)));
   }

   @Override
   public FP C(M3 var1, lz var2) {
      return H(w(new Object[0]).useItemOn(V3.p.player, tj.I(var1), PI.L(var2)));
   }

   private static MultiPlayerGameMode w(Object[] var0) {
      return V3.p.gameMode;
   }

   private static MultiPlayerGameMode S(Object[] var0) {
      return V3.p.gameMode;
   }

   static {
      long var0 = a ^ 50196767853456L;
      long var2 = var0 ^ 102718089886968L;
      a();
      F = new lI<>(var2, jg.class, GameType.class);
      w = new lI<>(var2, tW.class, ContainerInput.class);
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
         case 0 -> 29;
         case 1 -> 44;
         case 2 -> 25;
         case 3 -> 16;
         case 4 -> 40;
         case 5 -> 8;
         case 6 -> 48;
         case 7 -> 49;
         case 8 -> 37;
         case 9 -> 58;
         case 10 -> 27;
         case 11 -> 20;
         case 12 -> 57;
         case 13 -> 60;
         case 14 -> 3;
         case 15 -> 28;
         case 16 -> 53;
         case 17 -> 1;
         case 18 -> 56;
         case 19 -> 18;
         case 20 -> 10;
         case 21 -> 4;
         case 22 -> 59;
         case 23 -> 30;
         case 24 -> 14;
         case 25 -> 0;
         case 26 -> 61;
         case 27 -> 13;
         case 28 -> 24;
         case 29 -> 43;
         case 30 -> 6;
         case 31 -> 15;
         case 32 -> 7;
         case 33 -> 5;
         case 34 -> 36;
         case 35 -> 50;
         case 36 -> 47;
         case 37 -> 38;
         case 38 -> 42;
         case 39 -> 45;
         case 40 -> 52;
         case 41 -> 41;
         case 42 -> 51;
         case 43 -> 23;
         case 44 -> 34;
         case 45 -> 32;
         case 46 -> 26;
         case 47 -> 9;
         case 48 -> 35;
         case 49 -> 2;
         case 50 -> 46;
         case 51 -> 17;
         case 52 -> 33;
         case 53 -> 19;
         case 54 -> 12;
         case 55 -> 54;
         case 56 -> 63;
         case 57 -> 55;
         case 58 -> 39;
         case 59 -> 11;
         case 60 -> 21;
         case 61 -> 31;
         case 62 -> 62;
         default -> 22;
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
      b[0] = "\u00064|j";
      b[1] = "QTkir\u0013Z[z&\u0011\u001eOVuM$\u001c^Eia3\u0011";
      b[2] = "\u001b\u000bF=";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "<\u0000~bWm7\u000fo-6c<\u0004kw";
      b[5] = ">Y\u0010\tQ:=\u0005\u0007\f`\u001d\u0007\u0000O\u0001\u000eu{T\u0016\n\u0019D";
      b[6] = "\\a\u001bcZ\"Pg\u001d\u001eSAF=J}K:J3\u0018\u001eF!\u0002>\u0003eJ/P]";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, vv.class.getClassLoader());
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
            var12 = b(306723244130441L, 0L);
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
            var23 = b(306723244130441L, 0L);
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
            var23 = b(306723244130441L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 226 && var8 != 219 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/vv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
