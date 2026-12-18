package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.world.item.ItemStack;

public class mP {
   private final Map<ItemStack, TrackingItemStackRenderState> a;
   private long u;
   private static String s;
   private static final long b = odd.Qt(MethodHandles.lookup().lookupClass());
   private static final long c;
   private static final Object[] d = new Object[8];
   private static final String[] e = new String[8];

   public mP() {
      long var1 = b ^ 135779194778028L;
      super();
      this.a = new IdentityHashMap<>();
      this.u = c;
   }

   public TrackingItemStackRenderState L(ItemStack param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mP.b J
      // 03: ldc2_w 58098928678219
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1322921211488192934
      // 0b: lload 2
      // 0c: invokedynamic Æ (JJ)Ljava/lang/String; bsm=a/mP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: invokestatic a/C.W ()J
      // 18: lstore 5
      // 1a: ifnonnull 4a
      // 1d: lload 5
      // 1f: aload 0
      // 20: getfield a/mP.u J
      // 23: lcmp
      // 24: ifeq 50
      // 27: goto 34
      // 2a: ldc2_w 1322819296925781021
      // 2d: lload 2
      // 2e: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/mP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: getfield a/mP.a Ljava/util/Map;
      // 38: invokeinterface java/util/Map.clear ()V 1
      // 3d: goto 4a
      // 40: ldc2_w 1322819296925781021
      // 43: lload 2
      // 44: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/mP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: lload 5
      // 4d: putfield a/mP.u J
      // 50: aload 0
      // 51: getfield a/mP.a Ljava/util/Map;
      // 54: aload 1
      // 55: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 5a: checkcast net/minecraft/client/renderer/item/TrackingItemStackRenderState
      // 5d: astore 7
      // 5f: aload 7
      // 61: aload 4
      // 63: ifnonnull aa
      // 66: ifnonnull a8
      // 69: goto 76
      // 6c: ldc2_w 1322819296925781021
      // 6f: lload 2
      // 70: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/mP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: new net/minecraft/client/renderer/item/TrackingItemStackRenderState
      // 79: dup
      // 7a: invokespecial net/minecraft/client/renderer/item/TrackingItemStackRenderState.<init> ()V
      // 7d: astore 7
      // 7f: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 82: invokevirtual net/minecraft/client/Minecraft.getItemModelResolver ()Lnet/minecraft/client/renderer/item/ItemModelResolver;
      // 85: aload 7
      // 87: aload 1
      // 88: getstatic net/minecraft/world/item/ItemDisplayContext.GUI Lnet/minecraft/world/item/ItemDisplayContext;
      // 8b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 8e: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 91: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 94: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 97: bipush 0
      // 98: invokevirtual net/minecraft/client/renderer/item/ItemModelResolver.updateForTopItem (Lnet/minecraft/client/renderer/item/ItemStackRenderState;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/ItemOwner;I)V
      // 9b: aload 0
      // 9c: getfield a/mP.a Ljava/util/Map;
      // 9f: aload 1
      // a0: aload 7
      // a2: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // a7: pop
      // a8: aload 7
      // aa: areturn
      // try (11 -> 17): 18 a/Pl
      // try (12 -> 25): 26 a/Pl
      // try (39 -> 43): 44 a/Pl
   }

   public void j() {
      long var1 = b ^ 74496601953057L;
      this.a.clear();
      this.u = c;
   }

   public static void d(String var0) {
      s = var0;
   }

   public static String I() {
      return s;
   }

   static {
      long var5 = b ^ 10319676329359L;
      a();
      if (a<"Æ">(3071393788320575842L, var5) != null) {
         a<"Æ">("l7ArVc", 3071223372254169084L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5918266639681707586L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 41;
         case 2 -> 52;
         case 3 -> 8;
         case 4 -> 48;
         case 5 -> 12;
         case 6 -> 56;
         case 7 -> 28;
         case 8 -> 57;
         case 9 -> 54;
         case 10 -> 45;
         case 11 -> 23;
         case 12 -> 2;
         case 13 -> 6;
         case 14 -> 17;
         case 15 -> 21;
         case 16 -> 13;
         case 17 -> 50;
         case 18 -> 36;
         case 19 -> 1;
         case 20 -> 37;
         case 21 -> 10;
         case 22 -> 44;
         case 23 -> 55;
         case 24 -> 0;
         case 25 -> 30;
         case 26 -> 47;
         case 27 -> 60;
         case 28 -> 4;
         case 29 -> 34;
         case 30 -> 32;
         case 31 -> 22;
         case 32 -> 61;
         case 33 -> 59;
         case 34 -> 51;
         case 35 -> 26;
         case 36 -> 15;
         case 37 -> 35;
         case 38 -> 24;
         case 39 -> 11;
         case 40 -> 40;
         case 41 -> 58;
         case 42 -> 9;
         case 43 -> 25;
         case 44 -> 3;
         case 45 -> 16;
         case 46 -> 62;
         case 47 -> 63;
         case 48 -> 53;
         case 49 -> 38;
         case 50 -> 49;
         case 51 -> 42;
         case 52 -> 18;
         case 53 -> 27;
         case 54 -> 39;
         case 55 -> 29;
         case 56 -> 14;
         case 57 -> 7;
         case 58 -> 33;
         case 59 -> 20;
         case 60 -> 31;
         case 61 -> 43;
         case 62 -> 5;
         default -> 46;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "-;gm";
      d[1] = "MRaf";
      d[2] = "J\u001b\u0010QsTA\u0014\u0001\u001e\u000eLR\u0013\bW";
      d[3] = void.class;
      e[3] = "java/lang/Void";
      d[4] = "C$1/e\u0003H+ `\u0004\rC $:";
      d[5] = "zo.}\u0001V/i(\u0004Q5(4*=\rPi52v=\u000fqo{?GQ*h3\u0004";
      d[6] = "m{,h\u0013\u00078}*\u0011nd? ((\u001f\u0001~!0c/";
      d[7] = ":\u0015\u0005X!Ko\u0013\u0003!t(hG\\]\u007fS6I_\u001b\u001d\u0011=\u0017\u001cCfO3\u0014Z!";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, mP.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(345063764258304L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(345063764258304L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(345063764258304L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 204 && var8 != 'm' && var8 != 219 && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 198) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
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
         throw new RuntimeException("a/mP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
