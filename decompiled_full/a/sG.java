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
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;

public class sG {
   public static final sG z = new sG(Map.of());
   private final Map<String, Object> b;
   private static final long a = odd.Gb(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   sG(Map<String, Object> var1) {
      this.b = var1;
   }

   public static sG u(Map<String, ?> var0) {
      long var1 = a ^ 60706755759903L;
      long var3 = var1 ^ 131248376965057L;
      HashMap var5 = new HashMap(var0.size());
      var0.forEach((var3x, var4) -> {
         var3 = a ^ var3;
         long var5x = var3 ^ 30342947797712L;
         var5.put(var3x, ig.f(new Object[]{var5x, var4, var3x}));
      });
      return new sG(var5);
   }

   public boolean R(String var1) {
      return this.b.containsKey(var1);
   }

   public Set<String> v() {
      return this.b.keySet();
   }

   public int s() {
      return this.b.size();
   }

   public int h(String param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 111494381484774
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3716560938786078393
      // 0b: lload 3
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 7
      // 1d: astore 5
      // 1f: aload 7
      // 21: aload 5
      // 23: ifnonnull 48
      // 26: instanceof java/lang/Number
      // 29: ifeq 55
      // 2c: goto 39
      // 2f: ldc2_w -3716355188296210125
      // 32: lload 3
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 7
      // 3b: goto 48
      // 3e: ldc2_w -3716355188296210125
      // 41: lload 3
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast java/lang/Number
      // 4b: astore 6
      // 4d: aload 6
      // 4f: invokevirtual java/lang/Number.intValue ()I
      // 52: goto 56
      // 55: iload 2
      // 56: ireturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   public short z(String param1, short param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 64604369378924
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6276258512181123635
      // 0b: lload 3
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 7
      // 1d: astore 5
      // 1f: aload 7
      // 21: aload 5
      // 23: ifnonnull 48
      // 26: instanceof java/lang/Number
      // 29: ifeq 55
      // 2c: goto 39
      // 2f: ldc2_w -6276182779121054279
      // 32: lload 3
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 7
      // 3b: goto 48
      // 3e: ldc2_w -6276182779121054279
      // 41: lload 3
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast java/lang/Number
      // 4b: astore 6
      // 4d: aload 6
      // 4f: invokevirtual java/lang/Number.shortValue ()S
      // 52: goto 56
      // 55: iload 2
      // 56: ireturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   public Optional<String> y(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 42543713212604
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5893421553961852131
      // 0b: lload 2
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 6
      // 1d: astore 4
      // 1f: aload 6
      // 21: aload 4
      // 23: ifnonnull 48
      // 26: instanceof java/lang/String
      // 29: ifeq 55
      // 2c: goto 39
      // 2f: ldc2_w -5893354342034584727
      // 32: lload 2
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 6
      // 3b: goto 48
      // 3e: ldc2_w -5893354342034584727
      // 41: lload 2
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast java/lang/String
      // 4b: astore 5
      // 4d: aload 5
      // 4f: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 52: goto 58
      // 55: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 58: areturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   public Optional<byte[]> a(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 23895470757780
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6836904757742064587
      // 0b: lload 2
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 6
      // 1d: astore 4
      // 1f: aload 6
      // 21: aload 4
      // 23: ifnonnull 48
      // 26: instanceof [B
      // 29: ifeq 55
      // 2c: goto 39
      // 2f: ldc2_w -6836839744942914495
      // 32: lload 2
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 6
      // 3b: goto 48
      // 3e: ldc2_w -6836839744942914495
      // 41: lload 2
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast [B
      // 4b: astore 5
      // 4d: aload 5
      // 4f: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 52: goto 58
      // 55: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 58: areturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   public Optional<long[]> W(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 2598295070804
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2224348031072113653
      // 0b: lload 2
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 6
      // 1d: astore 4
      // 1f: aload 6
      // 21: aload 4
      // 23: ifnonnull 48
      // 26: instanceof [J
      // 29: ifeq 55
      // 2c: goto 39
      // 2f: ldc2_w 2224423755744574337
      // 32: lload 2
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 6
      // 3b: goto 48
      // 3e: ldc2_w 2224423755744574337
      // 41: lload 2
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast [J
      // 4b: astore 5
      // 4d: aload 5
      // 4f: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 52: goto 58
      // 55: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 58: areturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   public Optional<sG> L(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 47569767544194
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4393171686488781277
      // 0b: lload 2
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 6
      // 1d: astore 4
      // 1f: aload 6
      // 21: aload 4
      // 23: ifnonnull 48
      // 26: instanceof a/sG
      // 29: ifeq 55
      // 2c: goto 39
      // 2f: ldc2_w -4393098152405326249
      // 32: lload 2
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 6
      // 3b: goto 48
      // 3e: ldc2_w -4393098152405326249
      // 41: lload 2
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast a/sG
      // 4b: astore 5
      // 4d: aload 5
      // 4f: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 52: goto 58
      // 55: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 58: areturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   public sG s(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 6620144590805
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6242133229587061644
      // 0b: lload 2
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 6
      // 1d: astore 4
      // 1f: aload 6
      // 21: aload 4
      // 23: ifnonnull 48
      // 26: instanceof a/sG
      // 29: ifeq 52
      // 2c: goto 39
      // 2f: ldc2_w -6242066292448048128
      // 32: lload 2
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 6
      // 3b: goto 48
      // 3e: ldc2_w -6242066292448048128
      // 41: lload 2
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast a/sG
      // 4b: astore 5
      // 4d: aload 5
      // 4f: goto 55
      // 52: getstatic a/sG.z La/sG;
      // 55: areturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   public CuJ U(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sG.a J
      // 03: ldc2_w 115831117936796
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1015020456512815933
      // 0b: lload 2
      // 0c: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/sG.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: astore 6
      // 1d: astore 4
      // 1f: aload 6
      // 21: aload 4
      // 23: ifnonnull 48
      // 26: instanceof a/CuJ
      // 29: ifeq 52
      // 2c: goto 39
      // 2f: ldc2_w 1015234728062577481
      // 32: lload 2
      // 33: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 6
      // 3b: goto 48
      // 3e: ldc2_w 1015234728062577481
      // 41: lload 2
      // 42: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/sG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast a/CuJ
      // 4b: astore 5
      // 4d: aload 5
      // 4f: goto 55
      // 52: getstatic a/CuJ.K La/CuJ;
      // 55: areturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
   }

   @Override
   public String toString() {
      return this.b.toString();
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 5;
         case 2 -> 44;
         case 3 -> 7;
         case 4 -> 60;
         case 5 -> 53;
         case 6 -> 40;
         case 7 -> 13;
         case 8 -> 58;
         case 9 -> 62;
         case 10 -> 45;
         case 11 -> 39;
         case 12 -> 23;
         case 13 -> 25;
         case 14 -> 55;
         case 15 -> 17;
         case 16 -> 42;
         case 17 -> 57;
         case 18 -> 63;
         case 19 -> 6;
         case 20 -> 20;
         case 21 -> 9;
         case 22 -> 43;
         case 23 -> 32;
         case 24 -> 19;
         case 25 -> 61;
         case 26 -> 35;
         case 27 -> 27;
         case 28 -> 54;
         case 29 -> 8;
         case 30 -> 22;
         case 31 -> 48;
         case 32 -> 34;
         case 33 -> 38;
         case 34 -> 50;
         case 35 -> 21;
         case 36 -> 14;
         case 37 -> 41;
         case 38 -> 33;
         case 39 -> 51;
         case 40 -> 52;
         case 41 -> 1;
         case 42 -> 49;
         case 43 -> 4;
         case 44 -> 36;
         case 45 -> 0;
         case 46 -> 10;
         case 47 -> 18;
         case 48 -> 29;
         case 49 -> 11;
         case 50 -> 30;
         case 51 -> 3;
         case 52 -> 56;
         case 53 -> 31;
         case 54 -> 46;
         case 55 -> 47;
         case 56 -> 16;
         case 57 -> 24;
         case 58 -> 26;
         case 59 -> 37;
         case 60 -> 28;
         case 61 -> 59;
         case 62 -> 2;
         default -> 12;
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
      c[0] = "pp\u0017P";
      c[1] = "dN<\n\u001a$\u0011n7\u0005\u000bklv$\u0002\u0002\"\u0004";
      c[2] = "9d~\u001f";
      c[3] = "N\u0017Z?";
      c[4] = "R* &\u000f\u001bY%1in\u0015R.53";
      c[5] = "\u0016J)\n/\u0011HIz3\u001cc\u000e\u00048Nn\t\u0016J&3";
      c[6] = ";qx\u0000\u0005x?z$\u0017=(\u0002%y\u0003V#afd\u001e\u0004A8rk\u0017_\"{ovE=";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, sG.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(296855987786878L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(296855987786878L, 0L);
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
            var23 = b(296855987786878L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 239 && var8 != 181 && var8 != 'k') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/sG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
