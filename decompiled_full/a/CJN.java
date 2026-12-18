package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;

class CJN implements CEE {
   private final List<JF> V;
   private final List<@Nullable EntityRenderState> w;
   private final Runnable d;
   private final Runnable i;
   private static final long a = odd.gt(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   CJN(long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 114219284712134L;
      long var5 = var1 ^ 52759595611693L;
      super();
      this.V = new ArrayList<>();
      this.w = new ArrayList<>();
      this.d = this::m;
      this.i = this::O;
   }

   @Override
   public void w() {
   }

   @Override
   public void Z(CP7 var1) {
      this.V.add((JF)var1);
      oR.T();
   }

   @Override
   public void c() {
      long var1 = a ^ 58808635785921L;
      long var3 = var1 ^ 55418020755828L;
      oR.s(a<"z">(30468, 6467856729414290100L ^ var1), this.d);
      oR.s(a<"z">(28710, 3546111097599643029L ^ var1), this.i);
      oR.s(a<"z">(29475, 1079652341567082130L ^ var1), NW::e);
   }

   private void m(long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 25074852690278L;
      int var10000 = b<"Â">(-7013441744013590226L, var1);
      int var6 = 0;
      int var5 = var10000;

      while (var6 < this.V.size()) {
         JF var7 = this.V.get(var6);
         List var10001 = this.w;
         Entity var10002 = var7.N4();
         Object[] var10006 = new Object[]{null, null, var7.yR()};
         var10006[1] = var3;
         var10006[0] = var10002;
         var10001.add(NW.P(var10006));
         var6++;
         if (var5 == 0) {
            break;
         }
      }
   }

   private void O(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJN.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w 106089640080674
      // 0b: lxor
      // 0c: lstore 3
      // 0d: pop2
      // 0e: ldc2_w -6755267528915894843
      // 11: lload 1
      // 12: invokedynamic Â (JJ)I bsm=a/CJN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: bipush 0
      // 18: istore 6
      // 1a: istore 5
      // 1c: iload 6
      // 1e: aload 0
      // 1f: getfield a/CJN.V Ljava/util/List;
      // 22: invokeinterface java/util/List.size ()I 1
      // 27: if_icmpge b5
      // 2a: aload 0
      // 2b: getfield a/CJN.V Ljava/util/List;
      // 2e: iload 6
      // 30: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 35: checkcast a/JF
      // 38: astore 7
      // 3a: iload 5
      // 3c: aload 0
      // 3d: getfield a/CJN.w Ljava/util/List;
      // 40: iload 6
      // 42: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 47: checkcast net/minecraft/client/renderer/entity/state/EntityRenderState
      // 4a: astore 8
      // 4c: lload 1
      // 4d: lconst_1
      // 4e: lcmp
      // 4f: iflt b2
      // 52: ifeq b0
      // 55: aload 8
      // 57: ifnull ad
      // 5a: goto 67
      // 5d: ldc2_w -6755215185830804186
      // 60: lload 1
      // 61: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 7
      // 69: invokevirtual a/JF.N4 ()Lnet/minecraft/world/entity/Entity;
      // 6c: lload 3
      // 6d: aload 8
      // 6f: aload 7
      // 71: invokevirtual a/JF.yR ()F
      // 74: aload 7
      // 76: invokevirtual a/JF.mR ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 79: bipush 5
      // 7a: anewarray 4
      // 7d: dup_x1
      // 7e: swap
      // 7f: bipush 4
      // 80: swap
      // 81: aastore
      // 82: dup_x1
      // 83: swap
      // 84: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 87: bipush 3
      // 88: swap
      // 89: aastore
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 2
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x2
      // 90: dup_x2
      // 91: pop
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: bipush 1
      // 96: swap
      // 97: aastore
      // 98: dup_x1
      // 99: swap
      // 9a: bipush 0
      // 9b: swap
      // 9c: aastore
      // 9d: invokestatic a/NW.I ([Ljava/lang/Object;)V
      // a0: goto ad
      // a3: ldc2_w -6755215185830804186
      // a6: lload 1
      // a7: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: iinc 6 1
      // b0: iload 5
      // b2: ifne 1c
      // b5: return
      // try (38 -> 41): 42 a/Pl
      // try (39 -> 85): 86 a/Pl
   }

   static {
      a();
      long var0 = a ^ 116147627124548L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "±\u0011\u0015\rKµËz\u00875\u009d  \\¥\u009dÔÛ$©Â\u009fÏ& :Æ\u000f`Ì\u0001¢·±\u009a\u009cBwÎ\u0011L:·×¢$\u0017\u000b®u\u0090T$÷\u009e\u0005\b â\u0093¿*n(ªÛ\nÃ\u0012->i!»VØí·'\u0080ú¶9ô³kzÁ>b";
      int var8 = "±\u0011\u0015\rKµËz\u00875\u009d  \\¥\u009dÔÛ$©Â\u009fÏ& :Æ\u000f`Ì\u0001¢·±\u009a\u009cBwÎ\u0011L:·×¢$\u0017\u000b®u\u0090T$÷\u009e\u0005\b â\u0093¿*n(ªÛ\nÃ\u0012->i!»VØí·'\u0080ú¶9ô³kzÁ>b"
         .length();
      char var5 = 24;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1836;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/CJN", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CJN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 17;
         case 2 -> 21;
         case 3 -> 20;
         case 4 -> 1;
         case 5 -> 4;
         case 6 -> 34;
         case 7 -> 41;
         case 8 -> 36;
         case 9 -> 55;
         case 10 -> 63;
         case 11 -> 25;
         case 12 -> 15;
         case 13 -> 62;
         case 14 -> 35;
         case 15 -> 32;
         case 16 -> 40;
         case 17 -> 38;
         case 18 -> 31;
         case 19 -> 60;
         case 20 -> 58;
         case 21 -> 44;
         case 22 -> 24;
         case 23 -> 59;
         case 24 -> 2;
         case 25 -> 8;
         case 26 -> 37;
         case 27 -> 39;
         case 28 -> 29;
         case 29 -> 7;
         case 30 -> 57;
         case 31 -> 9;
         case 32 -> 45;
         case 33 -> 12;
         case 34 -> 22;
         case 35 -> 19;
         case 36 -> 53;
         case 37 -> 6;
         case 38 -> 16;
         case 39 -> 26;
         case 40 -> 46;
         case 41 -> 56;
         case 42 -> 47;
         case 43 -> 10;
         case 44 -> 42;
         case 45 -> 54;
         case 46 -> 61;
         case 47 -> 43;
         case 48 -> 48;
         case 49 -> 27;
         case 50 -> 33;
         case 51 -> 18;
         case 52 -> 0;
         case 53 -> 49;
         case 54 -> 50;
         case 55 -> 28;
         case 56 -> 14;
         case 57 -> 13;
         case 58 -> 51;
         case 59 -> 5;
         case 60 -> 3;
         case 61 -> 11;
         case 62 -> 52;
         default -> 30;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "0ndv\u0004";
      f[1] = "%9CN";
      f[2] = "v&gF";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "a\u0004\u0017\u001fA!j\u000b\u0006P /a\u0000\u0002\n";
      f[5] = "*5%2l$+t,/\u0011\u0012\u0013qz'm=o5*\u007f!V";
      f[6] = ")J\u001a_+U7\r\u001ed)i1H\u0011\u0001-\u0010/O\u001dd?\u0011<U\u000e\u001d!\u001600";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CJN.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(304009002924497L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(304009002924497L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(304009002924497L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 'k' && var8 != 's' && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CJN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
