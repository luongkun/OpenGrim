package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.AbstractMap.SimpleImmutableEntry;

public class b0 extends A7<Set<Integer>, b0> {
   private static AY[] x;
   private static final long a = odd.hD(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   public b0(N9 var1) {
      super(var1, Set.of());
   }

   public b0(xr var1, N9 var2) {
      super(var1, var2, Set.of());
   }

   public Set<Integer> p() {
      return this.f();
   }

   public b0 x(Set<Integer> var1) {
      return this.A(var1);
   }

   public b0 I(int... var1) {
      long var2 = a ^ 135553943866323L;
      String[] var10000 = b<"n">(4411847817356445470L, var2);
      TreeSet var5 = new TreeSet();
      int[] var6 = var1;
      int var7 = var6.length;
      int var8 = 0;
      String[] var4 = var10000;

      while (var8 < var7) {
         int var9 = var6[var8];
         var5.add(var9);
         var8++;
         if (var4 != null) {
            break;
         }
      }

      return this.A(var5);
   }

   public boolean B() {
      return this.f().contains(an.L.B().j().d());
   }

   public b0 I(Integer param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/b0.a J
      // 03: ldc2_w 24916815834595
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2663204253433732818
      // 0b: lload 2
      // 0c: invokedynamic n (JJ)[Ljava/lang/String; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 43
      // 19: invokevirtual a/b0.f ()Ljava/lang/Object;
      // 1c: checkcast java/util/Set
      // 1f: aload 1
      // 20: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 25: ifeq 44
      // 28: goto 35
      // 2b: ldc2_w -2663107302335813444
      // 2e: lload 2
      // 2f: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: goto 43
      // 39: ldc2_w -2663107302335813444
      // 3c: lload 2
      // 3d: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: areturn
      // 44: new java/util/TreeSet
      // 47: dup
      // 48: aload 0
      // 49: invokevirtual a/b0.f ()Ljava/lang/Object;
      // 4c: checkcast java/util/Collection
      // 4f: invokespecial java/util/TreeSet.<init> (Ljava/util/Collection;)V
      // 52: astore 5
      // 54: aload 5
      // 56: aload 1
      // 57: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 5c: pop
      // 5d: aload 0
      // 5e: aload 5
      // 60: invokevirtual a/b0.A (Ljava/lang/Object;)La/A7;
      // 63: checkcast a/b0
      // 66: areturn
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 22): 23 a/Pl
   }

   public b0 u(Integer param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/b0.a J
      // 03: ldc2_w 137087889149388
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4961542026926587647
      // 0b: lload 2
      // 0c: invokedynamic n (JJ)[Ljava/lang/String; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 43
      // 19: invokevirtual a/b0.f ()Ljava/lang/Object;
      // 1c: checkcast java/util/Set
      // 1f: aload 1
      // 20: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 25: ifne 44
      // 28: goto 35
      // 2b: ldc2_w -4961326302803195757
      // 2e: lload 2
      // 2f: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: goto 43
      // 39: ldc2_w -4961326302803195757
      // 3c: lload 2
      // 3d: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: areturn
      // 44: new java/util/TreeSet
      // 47: dup
      // 48: aload 0
      // 49: invokevirtual a/b0.f ()Ljava/lang/Object;
      // 4c: checkcast java/util/Collection
      // 4f: invokespecial java/util/TreeSet.<init> (Ljava/util/Collection;)V
      // 52: astore 5
      // 54: aload 5
      // 56: aload 1
      // 57: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 5c: pop
      // 5d: aload 0
      // 5e: aload 5
      // 60: invokevirtual a/b0.A (Ljava/lang/Object;)La/A7;
      // 63: checkcast a/b0
      // 66: areturn
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 22): 23 a/Pl
   }

   protected Set<Integer> w(Set<Integer> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/b0.a J
      // 03: ldc2_w 93606421127724
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3115041388911399199
      // 0b: lload 2
      // 0c: invokedynamic n (JJ)[Ljava/lang/String; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 61
      // 19: ifnull 51
      // 1c: goto 29
      // 1f: ldc2_w -3114804773530343565
      // 22: lload 2
      // 23: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 1
      // 2a: aload 4
      // 2c: ifnonnull 61
      // 2f: goto 3c
      // 32: ldc2_w -3114804773530343565
      // 35: lload 2
      // 36: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: invokeinterface java/util/Set.isEmpty ()Z 1
      // 41: ifeq 64
      // 44: goto 51
      // 47: ldc2_w -3114804773530343565
      // 4a: lload 2
      // 4b: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: invokestatic java/util/Set.of ()Ljava/util/Set;
      // 54: goto 61
      // 57: ldc2_w -3114804773530343565
      // 5a: lload 2
      // 5b: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/b0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: goto 6f
      // 64: new java/util/TreeSet
      // 67: dup
      // 68: aload 1
      // 69: invokespecial java/util/TreeSet.<init> (Ljava/util/Collection;)V
      // 6c: invokestatic java/util/Collections.unmodifiableSet (Ljava/util/Set;)Ljava/util/Set;
      // 6f: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (25 -> 33): 34 a/Pl
   }

   @Override
   protected CJQ j() {
      return kd.l(this.f());
   }

   @Override
   protected void r(CJQ var1) {
      long var2 = a ^ 137305541040281L;
      String[] var10000 = b<"n">(-1265494319854332844L, var2);
      TreeSet var5 = new TreeSet();
      Iterator var6 = var1.n().iterator();
      String[] var4 = var10000;

      while (true) {
         if (var6.hasNext()) {
            CJQ var7 = (CJQ)var6.next();

            try {
               if (var4 != null) {
                  break;
               }

               var5.add(var7.Q());
               if (var4 == null) {
                  continue;
               }
            } catch (Pl var8) {
               throw b<"n">(var8, -1265278067449963066L, var2);
            }
         }

         this.A(var5);
         break;
      }
   }

   public static void O(AY[] var0) {
      x = var0;
   }

   public static AY[] K() {
      return x;
   }

   static {
      long var0 = a ^ 67280091617825L;
      a();
      if (b<"n">(3227102746483603012L, var0) == null) {
         b<"n">(new AY[2], 3226869215878955060L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 60;
         case 1 -> 29;
         case 2 -> 35;
         case 3 -> 61;
         case 4 -> 2;
         case 5 -> 12;
         case 6 -> 15;
         case 7 -> 4;
         case 8 -> 21;
         case 9 -> 55;
         case 10 -> 58;
         case 11 -> 39;
         case 12 -> 62;
         case 13 -> 40;
         case 14 -> 54;
         case 15 -> 13;
         case 16 -> 52;
         case 17 -> 41;
         case 18 -> 27;
         case 19 -> 37;
         case 20 -> 9;
         case 21 -> 43;
         case 22 -> 28;
         case 23 -> 42;
         case 24 -> 26;
         case 25 -> 49;
         case 26 -> 18;
         case 27 -> 57;
         case 28 -> 14;
         case 29 -> 25;
         case 30 -> 34;
         case 31 -> 20;
         case 32 -> 24;
         case 33 -> 19;
         case 34 -> 23;
         case 35 -> 36;
         case 36 -> 22;
         case 37 -> 51;
         case 38 -> 32;
         case 39 -> 45;
         case 40 -> 16;
         case 41 -> 6;
         case 42 -> 53;
         case 43 -> 8;
         case 44 -> 63;
         case 45 -> 0;
         case 46 -> 17;
         case 47 -> 46;
         case 48 -> 33;
         case 49 -> 44;
         case 50 -> 1;
         case 51 -> 50;
         case 52 -> 5;
         case 53 -> 47;
         case 54 -> 31;
         case 55 -> 3;
         case 56 -> 30;
         case 57 -> 38;
         case 58 -> 7;
         case 59 -> 10;
         case 60 -> 11;
         case 61 -> 48;
         case 62 -> 59;
         default -> 56;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "+]6r";
      c[1] = "Lx&\u0019|\u00179X-\u0016mXD@>\u0011d\u0011,";
      c[2] = "\f70\"";
      c[3] = "|3Ka";
      c[4] = "\b\t\u00015iVh";
      c[5] = void.class;
      d[5] = "java/lang/Void";
      c[6] = "+)\u0015\u0003tKK";
      c[7] = ":\u0015Rm\u0003<1\u001aC\"b2:\u0011Gx";
      c[8] = "K}8\nZ>\u0011wx\u00179\u0019r$e\u0006\u00004C%aJE^Ix3LZ:O`?H9";
      c[9] = "]\u001c?\u00180\u001dS\u001ds\"9tI\u0013b\u001c9MM\u001ah\"";
      c[10] = "=c\u00112?IgiQ/\\@\u0004<Q~6O?y\u0017=\")>|\u001a%:\u0012{:Y1\\";
      c[11] = "\u0001\u000f\u007fzEo[\u0005?g&L8V\"v\u001fe\tW&:Z\u000f";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, b0.class.getClassLoader());
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(549765654720128L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(549765654720128L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(549765654720128L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 'w' && var8 != 203 && var8 != 217) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/b0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
