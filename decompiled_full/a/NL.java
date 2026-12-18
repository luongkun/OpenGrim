package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import native.Loader;

public class NL {
   private final Set<wX> j = new LinkedHashSet<>();
   private static long a;
   private static Object[] b;
   private static String[] c;

   public void F(Collection<wX> var1) {
      this.j.addAll(var1);
   }

   public native void B();

   public native int b();

   public boolean c(wX var1) {
      return this.j.contains(var1);
   }

   public native Set<wX> D();

   public void K(mz param1, il param2, tt param3, List<wX> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/NL.a J
      // 003: ldc2_w 96283309851102
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 53205917725321
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w 4616722918742697301
      // 016: lload 5
      // 018: invokedynamic ð (JJ)[Ljava/lang/String; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 4
      // 01f: invokeinterface java/util/List.clear ()V 1
      // 024: astore 9
      // 026: aload 0
      // 027: getfield a/NL.j Ljava/util/Set;
      // 02a: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 02f: astore 10
      // 031: aload 10
      // 033: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 038: ifeq 104
      // 03b: aload 10
      // 03d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 042: checkcast a/wX
      // 045: astore 11
      // 047: aload 9
      // 049: ifnonnull 11b
      // 04c: aload 2
      // 04d: aload 11
      // 04f: aload 9
      // 051: ifnonnull 093
      // 054: goto 062
      // 057: ldc2_w 4616874181286932380
      // 05a: lload 5
      // 05c: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: ldc2_w 4616496044738906475
      // 065: lload 5
      // 067: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ifne 090
      // 06f: goto 07d
      // 072: ldc2_w 4616874181286932380
      // 075: lload 5
      // 077: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 9
      // 07f: ifnull 031
      // 082: goto 090
      // 085: ldc2_w 4616874181286932380
      // 088: lload 5
      // 08a: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 2
      // 091: aload 11
      // 093: ldc2_w 4616468764087933233
      // 096: lload 5
      // 098: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: aload 9
      // 09f: ifnonnull 0d8
      // 0a2: ldc2_w 4618169364948783173
      // 0a5: lload 5
      // 0a7: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ifne 0db
      // 0af: goto 0bd
      // 0b2: ldc2_w 4616874181286932380
      // 0b5: lload 5
      // 0b7: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 3
      // 0be: aload 11
      // 0c0: ldc2_w 4616639914857960982
      // 0c3: lload 5
      // 0c5: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: goto 0d8
      // 0cd: ldc2_w 4616874181286932380
      // 0d0: lload 5
      // 0d2: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: ifnull 0f5
      // 0db: aload 10
      // 0dd: invokeinterface java/util/Iterator.remove ()V 1
      // 0e2: aload 9
      // 0e4: ifnull 031
      // 0e7: goto 0f5
      // 0ea: ldc2_w 4616874181286932380
      // 0ed: lload 5
      // 0ef: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/NL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 4
      // 0f7: aload 11
      // 0f9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0fe: pop
      // 0ff: aload 9
      // 101: ifnull 031
      // 104: aload 4
      // 106: invokestatic java/util/Collections.reverse (Ljava/util/List;)V
      // 109: aload 4
      // 10b: lload 7
      // 10d: aload 1
      // 10e: invokedynamic applyAsDouble (JLa/mz;)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/NL.lambda$standing$0 (JLa/mz;La/wX;)D, (La/wX;)D ]
      // 113: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 116: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 11b: return
      // try (27 -> 33): 34 a/Pl
      // try (29 -> 42): 43 a/Pl
      // try (38 -> 49): 50 a/Pl
      // try (56 -> 65): 66 a/Pl
      // try (61 -> 75): 76 a/Pl
      // try (80 -> 85): 86 a/Pl
   }

   private static native double n(Object[] var0);

   static {
      Loader.initClass(NL.class);
      _bb53ddba097fad3a2a52b958a874541a();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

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
            var12 = b(883139147796229L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _bb53ddba097fad3a2a52b958a874541a();
}
