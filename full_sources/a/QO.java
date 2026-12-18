package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaConversionException;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class QO {
   private static final Z[] I;
   private static final Map<Class<? extends Jn>, Z[]> v;
   private static final Map<Method, MethodHandle> S;
   private static final Lookup p;
   private static final MethodType R;
   private static final MethodType w;
   private static final Comparator<Z> X;
   private static final Object c;
   private static final String a;
   private static final ThreadLocal<Object> W;
   private static volatile boolean t;
   private static final long b = odd.wx(MethodHandles.lookup().lookupClass());
   private static final long d;
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public static Object a() {
      return W.get();
   }

   static Object h(Object[] var0) {
      Object var2 = W.get();
      W.set(var0[0]);
      return var2;
   }

   static void C(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: astore 1
      // 0f: pop
      // 10: getstatic a/QO.b J
      // 13: lload 2
      // 14: lxor
      // 15: lstore 2
      // 16: ldc2_w -4843220110662416947
      // 19: lload 2
      // 1a: invokedynamic Ô (JJ)Z bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: istore 4
      // 21: aload 1
      // 22: ifnonnull 3d
      // 25: getstatic a/QO.W Ljava/lang/ThreadLocal;
      // 28: invokevirtual java/lang/ThreadLocal.remove ()V
      // 2b: iload 4
      // 2d: ifne 51
      // 30: goto 3d
      // 33: ldc2_w -4842909878089969461
      // 36: lload 2
      // 37: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: getstatic a/QO.W Ljava/lang/ThreadLocal;
      // 40: aload 1
      // 41: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 44: goto 51
      // 47: ldc2_w -4842909878089969461
      // 4a: lload 2
      // 4b: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: return
      // try (20 -> 26): 27 java/lang/RuntimeException
      // try (22 -> 34): 35 java/lang/RuntimeException
   }

   public static <T> T w(Object var0, Supplier<T> var1) {
      long var2 = b ^ 2007697319723L;
      long var4 = var2 ^ 81960818990048L;
      Object var6 = h(new Object[]{var0});

      try {
         return (T)var1.get();
      } finally {
         C(new Object[]{var6, var4});
      }
   }

   public static boolean j() {
      return OfflineModuleState.eventsReady();
   }

   public static void i() {
      long var0 = b ^ 71603557164344L;
      t = (boolean)((int)d);
   }

   public static void f(Object var0) {
      Q(var0, null);
   }

   public static void Q(Object var0, Class<? extends Jn> var1) {
      long var2 = b ^ 56285515825613L;
      long var4 = var2 ^ 18861141089665L;
      long var6 = var2 ^ 12793968079645L;
      synchronized (c) {
         Class var9 = var0.getClass();

         while (true) {
            try {
               if (var9 == null || var9 == Object.class) {
                  return;
               }
            } catch (RuntimeException var16) {
               throw a<"Ô">(var16, -5123423634462894876L, var2);
            }

            Method[] var10 = var9.getDeclaredMethods();

            for (Method var14 : var10) {
               try {
                  if (b(new Object[]{var14, var6, var1})) {
                     Y(new Object[]{var4, var14, var0});
                  }
               } catch (RuntimeException var17) {
                  throw a<"Ô">(var17, -5123423634462894876L, var2);
               }
            }

            var9 = var9.getSuperclass();
         }
      }
   }

   private static boolean b(Object[] param0) {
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
      // 04: checkcast java/lang/Class
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast java/lang/reflect/Method
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/QO.b J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: aload 4
      // 23: invokevirtual java/lang/reflect/Method.getParameterCount ()I
      // 26: bipush 1
      // 27: if_icmpne e5
      // 2a: aload 1
      // 2b: lconst_0
      // 2c: lload 2
      // 2d: lcmp
      // 2e: ifgt 5e
      // 31: ifnull 5c
      // 34: goto 41
      // 37: ldc2_w 8273663183057805008
      // 3a: lload 2
      // 3b: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 4
      // 43: invokevirtual java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 46: bipush 0
      // 47: aaload
      // 48: aload 1
      // 49: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 4c: ifeq e5
      // 4f: goto 5c
      // 52: ldc2_w 8273663183057805008
      // 55: lload 2
      // 56: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ldc a/Jn
      // 5e: aload 4
      // 60: invokevirtual java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 63: bipush 0
      // 64: aaload
      // 65: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 68: ifeq e5
      // 6b: goto 78
      // 6e: ldc2_w 8273663183057805008
      // 71: lload 2
      // 72: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 4
      // 7a: ldc a/EventHandler
      // 7c: invokevirtual java/lang/reflect/Method.isAnnotationPresent (Ljava/lang/Class;)Z
      // 7f: ifeq e5
      // 82: goto 8f
      // 85: ldc2_w 8273663183057805008
      // 88: lload 2
      // 89: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 4
      // 91: invokevirtual java/lang/reflect/Method.getReturnType ()Ljava/lang/Class;
      // 94: getstatic java/lang/Void.TYPE Ljava/lang/Class;
      // 97: if_acmpne e5
      // 9a: goto a7
      // 9d: ldc2_w 8273663183057805008
      // a0: lload 2
      // a1: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: aload 4
      // a9: invokevirtual java/lang/reflect/Method.getModifiers ()I
      // ac: invokestatic java/lang/reflect/Modifier.isPublic (I)Z
      // af: ifeq e5
      // b2: goto bf
      // b5: ldc2_w 8273663183057805008
      // b8: lload 2
      // b9: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: aload 4
      // c1: invokevirtual java/lang/reflect/Method.getModifiers ()I
      // c4: invokestatic java/lang/reflect/Modifier.isStatic (I)Z
      // c7: ifne e5
      // ca: goto d7
      // cd: ldc2_w 8273663183057805008
      // d0: lload 2
      // d1: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: bipush 1
      // d8: goto e6
      // db: ldc2_w 8273663183057805008
      // de: lload 2
      // df: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: athrow
      // e5: bipush 0
      // e6: ireturn
      // try (22 -> 32): 33 java/lang/RuntimeException
      // try (26 -> 44): 45 java/lang/RuntimeException
      // try (37 -> 56): 57 java/lang/RuntimeException
      // try (49 -> 65): 66 java/lang/RuntimeException
      // try (61 -> 74): 75 java/lang/RuntimeException
      // try (70 -> 83): 84 java/lang/RuntimeException
      // try (79 -> 92): 93 java/lang/RuntimeException
      // try (88 -> 99): 99 java/lang/RuntimeException
   }

   private static void Y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/reflect/Method
      // 07: astore 1
      // 08: dup
      // 09: bipush 2
      // 0a: aaload
      // 0b: astore 2
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 3
      // 16: pop
      // 17: getstatic a/QO.b J
      // 1a: lload 3
      // 1b: lxor
      // 1c: lstore 3
      // 1d: aload 1
      // 1e: invokevirtual java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 21: bipush 0
      // 22: aaload
      // 23: ldc a/Jn
      // 25: invokevirtual java/lang/Class.asSubclass (Ljava/lang/Class;)Ljava/lang/Class;
      // 28: astore 5
      // 2a: getstatic a/QO.v Ljava/util/Map;
      // 2d: aload 5
      // 2f: getstatic a/QO.I [La/Z;
      // 32: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 37: checkcast [La/Z;
      // 3a: astore 6
      // 3c: aload 6
      // 3e: astore 7
      // 40: aload 7
      // 42: arraylength
      // 43: istore 8
      // 45: bipush 0
      // 46: istore 9
      // 48: iload 9
      // 4a: iload 8
      // 4c: if_icmpge 98
      // 4f: aload 7
      // 51: iload 9
      // 53: aaload
      // 54: lload 3
      // 55: lconst_0
      // 56: lcmp
      // 57: iflt c5
      // 5a: astore 10
      // 5c: lconst_1
      // 5d: lload 3
      // 5e: lcmp
      // 5f: ifgt 92
      // 62: aload 10
      // 64: invokevirtual a/Z.GD ()Ljava/lang/Object;
      // 67: aload 2
      // 68: if_acmpne 8f
      // 6b: aload 10
      // 6d: invokevirtual a/Z.ze ()Ljava/lang/reflect/Method;
      // 70: aload 1
      // 71: invokevirtual java/lang/reflect/Method.equals (Ljava/lang/Object;)Z
      // 74: ifeq 8f
      // 77: goto 84
      // 7a: ldc2_w 2039548241838747724
      // 7d: lload 3
      // 7e: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: return
      // 85: ldc2_w 2039548241838747724
      // 88: lload 3
      // 89: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: iinc 9 1
      // 92: lconst_0
      // 93: lload 3
      // 94: lcmp
      // 95: iflt 48
      // 98: new a/Z
      // 9b: dup
      // 9c: aload 2
      // 9d: aload 1
      // 9e: aload 1
      // 9f: aload 2
      // a0: bipush 2
      // a1: anewarray 4
      // a4: dup_x1
      // a5: swap
      // a6: bipush 1
      // a7: swap
      // a8: aastore
      // a9: dup_x1
      // aa: swap
      // ab: bipush 0
      // ac: swap
      // ad: aastore
      // ae: invokestatic a/QO.c ([Ljava/lang/Object;)La/aB;
      // b1: aload 1
      // b2: ldc a/EventHandler
      // b4: invokevirtual java/lang/reflect/Method.getAnnotation (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
      // b7: checkcast a/EventHandler
      // ba: invokeinterface a/EventHandler.priority ()La/Priority; 1
      // bf: invokevirtual a/Priority.getPriority ()I
      // c2: invokespecial a/Z.<init> (Ljava/lang/Object;Ljava/lang/reflect/Method;La/aB;I)V
      // c5: astore 7
      // c7: aload 6
      // c9: aload 6
      // cb: arraylength
      // cc: bipush 1
      // cd: iadd
      // ce: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // d1: checkcast [La/Z;
      // d4: astore 8
      // d6: aload 8
      // d8: aload 6
      // da: arraylength
      // db: aload 7
      // dd: aastore
      // de: aload 8
      // e0: getstatic a/QO.X Ljava/util/Comparator;
      // e3: invokestatic java/util/Arrays.sort ([Ljava/lang/Object;Ljava/util/Comparator;)V
      // e6: getstatic a/QO.v Ljava/util/Map;
      // e9: aload 5
      // eb: aload 8
      // ed: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // f2: pop
      // f3: return
      // try (56 -> 65): 66 java/lang/RuntimeException
      // try (60 -> 71): 71 java/lang/RuntimeException
   }

   private static aB c(Object[] var0) {
      Method var1 = (Method)var0[0];
      MethodHandle var3 = S.computeIfAbsent(var1, QO::a);

      try {
         return (aB)var3.invokeExact((Object)var0[1]);
      } catch (RuntimeException | Error var5) {
         throw var5;
      } catch (Throwable var6) {
         throw new IllegalStateException(var6);
      }
   }

   private static MethodHandle a(Method var0) {
      try {
         Class var1 = var0.getDeclaringClass();
         Class var2 = var0.getParameterTypes()[0];
         Lookup var3 = MethodHandles.privateLookupIn(var1, p);
         MethodHandle var4 = var3.unreflect(var0);
         CallSite var5 = LambdaMetafactory.metafactory(var3, a, MethodType.methodType(aB.class, var1), R, var4, MethodType.methodType(void.class, var2));
         return var5.getTarget().asType(w);
      } catch (IllegalAccessException | LambdaConversionException var6) {
         throw new IllegalStateException(var6);
      }
   }

   public static void a(Object param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/QO.b J
      // 003: ldc2_w 109398710777721
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 108838720800081
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -8191402371350366378
      // 013: lload 1
      // 014: invokedynamic Ô (JJ)Z bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: getstatic a/QO.c Ljava/lang/Object;
      // 01c: dup
      // 01d: astore 6
      // 01f: monitorenter
      // 020: istore 5
      // 022: getstatic a/QO.v Ljava/util/Map;
      // 025: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 02a: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 02f: astore 7
      // 031: aload 7
      // 033: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 038: ifeq 108
      // 03b: aload 7
      // 03d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 042: checkcast java/util/Map$Entry
      // 045: astore 8
      // 047: iload 5
      // 049: aload 8
      // 04b: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 050: checkcast [La/Z;
      // 053: astore 9
      // 055: ifeq 10b
      // 058: lload 3
      // 059: aload 9
      // 05b: aload 0
      // 05c: bipush 3
      // 05d: anewarray 4
      // 060: dup_x1
      // 061: swap
      // 062: bipush 2
      // 063: swap
      // 064: aastore
      // 065: dup_x1
      // 066: swap
      // 067: bipush 1
      // 068: swap
      // 069: aastore
      // 06a: dup_x2
      // 06b: dup_x2
      // 06c: pop
      // 06d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 070: bipush 0
      // 071: swap
      // 072: aastore
      // 073: invokestatic a/QO.S ([Ljava/lang/Object;)[La/Z;
      // 076: astore 10
      // 078: aload 10
      // 07a: iload 5
      // 07c: ifeq 0a5
      // 07f: aload 9
      // 081: if_acmpne 0a3
      // 084: goto 091
      // 087: ldc2_w -8191589127714921904
      // 08a: lload 1
      // 08b: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: iload 5
      // 093: ifne 031
      // 096: goto 0a3
      // 099: ldc2_w -8191589127714921904
      // 09c: lload 1
      // 09d: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 10
      // 0a5: arraylength
      // 0a6: iload 5
      // 0a8: ifeq 102
      // 0ab: ifne 0df
      // 0ae: goto 0bb
      // 0b1: ldc2_w -8191589127714921904
      // 0b4: lload 1
      // 0b5: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: getstatic a/QO.v Ljava/util/Map;
      // 0be: aload 8
      // 0c0: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0c5: aload 9
      // 0c7: invokeinterface java/util/Map.remove (Ljava/lang/Object;Ljava/lang/Object;)Z 3
      // 0cc: pop
      // 0cd: iload 5
      // 0cf: ifne 103
      // 0d2: goto 0df
      // 0d5: ldc2_w -8191589127714921904
      // 0d8: lload 1
      // 0d9: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: getstatic a/QO.v Ljava/util/Map;
      // 0e2: aload 8
      // 0e4: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0e9: checkcast java/lang/Class
      // 0ec: aload 9
      // 0ee: aload 10
      // 0f0: invokeinterface java/util/Map.replace (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z 4
      // 0f5: goto 102
      // 0f8: ldc2_w -8191589127714921904
      // 0fb: lload 1
      // 0fc: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: pop
      // 103: iload 5
      // 105: ifne 031
      // 108: aload 6
      // 10a: monitorexit
      // 10b: goto 116
      // 10e: astore 11
      // 110: aload 6
      // 112: monitorexit
      // 113: aload 11
      // 115: athrow
      // 116: ldc2_w -8191439957635599355
      // 119: lload 1
      // 11a: invokedynamic Ô (JJ)Z bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ifne 14c
      // 122: iload 5
      // 124: ifeq 142
      // 127: goto 134
      // 12a: ldc2_w -8191589127714921904
      // 12d: lload 1
      // 12e: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: bipush 0
      // 135: goto 143
      // 138: ldc2_w -8191589127714921904
      // 13b: lload 1
      // 13c: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: bipush 1
      // 143: ldc2_w -8191235447756637722
      // 146: lload 1
      // 147: invokedynamic Ô (ZJJ)V bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: return
      // try (86 -> 106): 107 java/lang/RuntimeException
      // try (80 -> 94): 95 java/lang/RuntimeException
      // try (77 -> 81): 82 java/lang/RuntimeException
      // try (62 -> 71): 72 java/lang/RuntimeException
      // try (59 -> 64): 65 java/lang/RuntimeException
      // try (18 -> 116): 117 null
      // try (117 -> 120): 117 null
      // try (122 -> 128): 129 java/lang/RuntimeException
      // try (126 -> 135): 135 java/lang/RuntimeException
   }

   private static Z[] S(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast [La/Z;
      // 011: astore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: astore 3
      // 017: pop
      // 018: getstatic a/QO.b J
      // 01b: lload 1
      // 01c: lxor
      // 01d: lstore 1
      // 01e: bipush 0
      // 01f: istore 6
      // 021: aload 4
      // 023: astore 7
      // 025: aload 7
      // 027: arraylength
      // 028: istore 8
      // 02a: ldc2_w -996942438203126994
      // 02d: lload 1
      // 02e: invokedynamic Ô (JJ)Z bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: bipush 0
      // 034: istore 9
      // 036: istore 5
      // 038: iload 9
      // 03a: iload 8
      // 03c: if_icmpge 097
      // 03f: aload 7
      // 041: lconst_0
      // 042: lload 1
      // 043: lcmp
      // 044: ifge 0d6
      // 047: iload 9
      // 049: aaload
      // 04a: astore 10
      // 04c: iload 5
      // 04e: ifeq 0d4
      // 051: iload 5
      // 053: lconst_1
      // 054: lload 1
      // 055: lcmp
      // 056: ifgt 094
      // 059: ifeq 092
      // 05c: goto 069
      // 05f: ldc2_w -997039593160974808
      // 062: lload 1
      // 063: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 10
      // 06b: invokevirtual a/Z.GD ()Ljava/lang/Object;
      // 06e: aload 3
      // 06f: if_acmpeq 08f
      // 072: goto 07f
      // 075: ldc2_w -997039593160974808
      // 078: lload 1
      // 079: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: iinc 6 1
      // 082: goto 08f
      // 085: ldc2_w -997039593160974808
      // 088: lload 1
      // 089: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: iinc 9 1
      // 092: iload 5
      // 094: ifne 038
      // 097: lconst_0
      // 098: lload 1
      // 099: lcmp
      // 09a: ifgt 0d4
      // 09d: iload 6
      // 09f: iload 5
      // 0a1: lconst_0
      // 0a2: lload 1
      // 0a3: lcmp
      // 0a4: ifgt 0ad
      // 0a7: ifeq 0d2
      // 0aa: aload 4
      // 0ac: arraylength
      // 0ad: if_icmpne 0ca
      // 0b0: goto 0bd
      // 0b3: ldc2_w -997039593160974808
      // 0b6: lload 1
      // 0b7: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 4
      // 0bf: areturn
      // 0c0: ldc2_w -997039593160974808
      // 0c3: lload 1
      // 0c4: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: iload 6
      // 0cc: anewarray 226
      // 0cf: astore 7
      // 0d1: bipush 0
      // 0d2: istore 8
      // 0d4: aload 4
      // 0d6: astore 9
      // 0d8: aload 9
      // 0da: arraylength
      // 0db: istore 10
      // 0dd: bipush 0
      // 0de: istore 11
      // 0e0: iload 11
      // 0e2: iload 10
      // 0e4: if_icmpge 13b
      // 0e7: aload 9
      // 0e9: iload 5
      // 0eb: ldc2_w -5043672146369414506
      // 0ee: lload 1
      // 0ef: lcmp
      // 0f0: ifge 0f8
      // 0f3: ifeq 13d
      // 0f6: iload 11
      // 0f8: aaload
      // 0f9: astore 12
      // 0fb: iload 5
      // 0fd: lconst_1
      // 0fe: lload 1
      // 0ff: lcmp
      // 100: ifgt 138
      // 103: ifeq 136
      // 106: aload 12
      // 108: invokevirtual a/Z.GD ()Ljava/lang/Object;
      // 10b: aload 3
      // 10c: if_acmpeq 133
      // 10f: goto 11c
      // 112: ldc2_w -997039593160974808
      // 115: lload 1
      // 116: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 7
      // 11e: iload 8
      // 120: iinc 8 1
      // 123: aload 12
      // 125: aastore
      // 126: goto 133
      // 129: ldc2_w -997039593160974808
      // 12c: lload 1
      // 12d: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/QO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: iinc 11 1
      // 136: iload 5
      // 138: ifne 0e0
      // 13b: aload 7
      // 13d: areturn
      // try (45 -> 53): 54 java/lang/RuntimeException
      // try (47 -> 62): 63 java/lang/RuntimeException
      // try (58 -> 68): 69 java/lang/RuntimeException
      // try (80 -> 90): 91 java/lang/RuntimeException
      // try (87 -> 97): 97 java/lang/RuntimeException
      // try (126 -> 136): 137 java/lang/RuntimeException
      // try (132 -> 146): 147 java/lang/RuntimeException
   }

   static Z[] i(Object[] var0) {
      return v.getOrDefault(var0[0], I);
   }

   public static void m() {
      synchronized (c) {
         v.clear();
         S.clear();
      }
   }

   static {
      b();
      long var0 = b ^ 99376199487916L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3486043488413855862L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      d = var7;
      I = new Z[0];
      v = new ConcurrentHashMap<>();
      S = new HashMap<>();
      p = MethodHandles.lookup();
      R = MethodType.methodType(void.class, Jn.class);
      w = MethodType.methodType(aB.class, Object.class);
      X = Comparator.comparingInt(Z::Kk).reversed();
      c = new Object();
      a = aB.class.getDeclaredMethods()[0].getName();
      W = new ThreadLocal<>();
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 10;
         case 2 -> 22;
         case 3 -> 40;
         case 4 -> 8;
         case 5 -> 2;
         case 6 -> 14;
         case 7 -> 52;
         case 8 -> 27;
         case 9 -> 45;
         case 10 -> 49;
         case 11 -> 16;
         case 12 -> 41;
         case 13 -> 61;
         case 14 -> 17;
         case 15 -> 23;
         case 16 -> 53;
         case 17 -> 44;
         case 18 -> 0;
         case 19 -> 5;
         case 20 -> 59;
         case 21 -> 39;
         case 22 -> 34;
         case 23 -> 19;
         case 24 -> 37;
         case 25 -> 57;
         case 26 -> 47;
         case 27 -> 48;
         case 28 -> 20;
         case 29 -> 38;
         case 30 -> 31;
         case 31 -> 15;
         case 32 -> 43;
         case 33 -> 54;
         case 34 -> 50;
         case 35 -> 11;
         case 36 -> 62;
         case 37 -> 25;
         case 38 -> 24;
         case 39 -> 4;
         case 40 -> 6;
         case 41 -> 9;
         case 42 -> 32;
         case 43 -> 3;
         case 44 -> 55;
         case 45 -> 46;
         case 46 -> 28;
         case 47 -> 7;
         case 48 -> 58;
         case 49 -> 36;
         case 50 -> 60;
         case 51 -> 1;
         case 52 -> 42;
         case 53 -> 18;
         case 54 -> 26;
         case 55 -> 33;
         case 56 -> 13;
         case 57 -> 21;
         case 58 -> 12;
         case 59 -> 63;
         case 60 -> 51;
         case 61 -> 56;
         case 62 -> 30;
         default -> 35;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "_G\u001cf";
      e[1] = "\t\u0012EZ\u0018F\u0002\u001dT\u0015d_\r\u0007ZVSo\u001b\u0010VKBC\f\u001d";
      e[2] = "\u0017\u0014{\u0019";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "2Y<J";
      e[6] = "\\\u0014\u0010\f1PW\u001b\u0001CP^\\\u0010\u0005\u0019";
      e[7] = "f\u0004L7bHb\u0006Q\u000f6w6TMm%Js\u000eCa_N6\fNub\u000bl\u0002B\u000f";
      e[8] = "v\u001b<^5hr\u0019w\u001bM*O]'[*n#\u0002\"\f<Q";
      e[9] = "5\u0016Pp\u007fXe\u0017\u0015h@h\u000eNM2'\u001eb\u0011He1!";
      e[10] = "VV)U\u0014\u001aRTb\u0010lOo\u00102P\u000b\u001c\u0003O7\u0007\u001d#T\u0013=\u0005PQ\u0013Ho\u0014l";
      e[11] = "\u001c8@_fg\u0018:\u000b\u001a\u001e1%~[ZyaI!^\ro^";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, QO.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(455024360313280L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(455024360313280L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(455024360313280L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 'F' && var8 != 199 && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("a/QO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
