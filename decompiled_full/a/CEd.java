package a;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

class CEd {
   private long V;
   private long C;
   private yn y;
   private boolean U;
   private int u;
   private int Y;
   private int W;
   private int K;
   private int g;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] h;

   boolean l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CEd.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1258734562781989202
      // 15: lload 2
      // 16: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/CEd.V J
      // 21: aload 4
      // 23: ifnonnull 49
      // 26: lconst_0
      // 27: lcmp
      // 28: ifeq 65
      // 2b: goto 38
      // 2e: ldc2_w -1258844943041591487
      // 31: lload 2
      // 32: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/CEd.V J
      // 3c: goto 49
      // 3f: ldc2_w -1258844943041591487
      // 42: lload 2
      // 43: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: invokestatic org/lwjgl/glfw/GLFW.glfwWindowShouldClose (J)Z
      // 4c: aload 4
      // 4e: ifnonnull 62
      // 51: ifne 65
      // 54: goto 61
      // 57: ldc2_w -1258844943041591487
      // 5a: lload 2
      // 5b: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 1
      // 62: goto 66
      // 65: bipush 0
      // 66: ireturn
      // try (16 -> 23): 24 a/Pl
      // try (20 -> 30): 31 a/Pl
      // try (35 -> 39): 40 a/Pl
   }

   native void F(Object[] var1);

   boolean n(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CEd.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 28076387016690
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 126762218516498
      // 1e: lxor
      // 1f: lstore 6
      // 21: dup2
      // 22: ldc2_w 61479828947695
      // 25: lxor
      // 26: lstore 8
      // 28: dup2
      // 29: ldc2_w 137844981557266
      // 2c: lxor
      // 2d: lstore 10
      // 2f: pop2
      // 30: ldc2_w -6028301088539397007
      // 33: lload 2
      // 34: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: astore 12
      // 3b: aload 0
      // 3c: aload 12
      // 3e: ifnonnull b2
      // 41: lload 6
      // 43: bipush 1
      // 44: anewarray 4
      // 47: dup_x2
      // 48: dup_x2
      // 49: pop
      // 4a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d: bipush 0
      // 4e: swap
      // 4f: aastore
      // 50: ldc2_w -6029153749558341413
      // 53: lload 2
      // 54: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ifeq a4
      // 5c: goto 69
      // 5f: ldc2_w -6027908958689639010
      // 62: lload 2
      // 63: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: aload 12
      // 6c: ifnonnull cd
      // 6f: goto 7c
      // 72: ldc2_w -6027908958689639010
      // 75: lload 2
      // 76: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: lload 4
      // 7e: bipush 1
      // 7f: anewarray 4
      // 82: dup_x2
      // 83: dup_x2
      // 84: pop
      // 85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: ldc2_w -6028935378429064345
      // 8e: lload 2
      // 8f: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ifne cc
      // 97: goto a4
      // 9a: ldc2_w -6027908958689639010
      // 9d: lload 2
      // 9e: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: aload 0
      // a5: goto b2
      // a8: ldc2_w -6027908958689639010
      // ab: lload 2
      // ac: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: lload 8
      // b4: bipush 1
      // b5: anewarray 4
      // b8: dup_x2
      // b9: dup_x2
      // ba: pop
      // bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // be: bipush 0
      // bf: swap
      // c0: aastore
      // c1: ldc2_w -6028160307212359844
      // c4: lload 2
      // c5: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: bipush 0
      // cb: ireturn
      // cc: aload 0
      // cd: lload 10
      // cf: bipush 1
      // d0: anewarray 4
      // d3: dup_x2
      // d4: dup_x2
      // d5: pop
      // d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d9: bipush 0
      // da: swap
      // db: aastore
      // dc: ldc2_w -6028245173880007433
      // df: lload 2
      // e0: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: bipush 1
      // e6: ireturn
      // try (34 -> 51): 52 a/Pl
      // try (37 -> 59): 60 a/Pl
      // try (56 -> 78): 79 a/Pl
      // try (64 -> 84): 85 a/Pl
   }

   private void Q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/CEd.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 18209640476296
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 87913833434638
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 78632310506069
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w 8541109133849849518
      // 02c: lload 2
      // 02d: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: bipush 1
      // 033: newarray 10
      // 035: astore 11
      // 037: astore 10
      // 039: bipush 1
      // 03a: newarray 10
      // 03c: astore 12
      // 03e: aload 10
      // 040: aload 0
      // 041: lload 4
      // 043: bipush 1
      // 044: anewarray 4
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: ldc2_w 8542330505322640284
      // 053: lload 2
      // 054: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: aload 11
      // 05b: aload 12
      // 05d: invokestatic org/lwjgl/glfw/GLFW.glfwGetWindowPos (J[I[I)V
      // 060: aload 11
      // 062: bipush 0
      // 063: iaload
      // 064: aload 0
      // 065: getfield a/CEd.u I
      // 068: isub
      // 069: istore 13
      // 06b: aload 12
      // 06d: bipush 0
      // 06e: iaload
      // 06f: aload 0
      // 070: getfield a/CEd.u I
      // 073: isub
      // 074: istore 14
      // 076: ifnonnull 0d0
      // 079: iload 13
      // 07b: aload 0
      // 07c: getfield a/CEd.Y I
      // 07f: if_icmpne 0b7
      // 082: goto 08f
      // 085: ldc2_w 8540972398862409537
      // 088: lload 2
      // 089: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: iload 14
      // 091: aload 10
      // 093: ifnonnull 0f4
      // 096: goto 0a3
      // 099: ldc2_w 8540972398862409537
      // 09c: lload 2
      // 09d: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: getfield a/CEd.W I
      // 0a7: if_icmpeq 0db
      // 0aa: goto 0b7
      // 0ad: ldc2_w 8540972398862409537
      // 0b0: lload 2
      // 0b1: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: iload 13
      // 0ba: putfield a/CEd.Y I
      // 0bd: aload 0
      // 0be: iload 14
      // 0c0: putfield a/CEd.W I
      // 0c3: goto 0d0
      // 0c6: ldc2_w 8540972398862409537
      // 0c9: lload 2
      // 0ca: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: getfield a/CEd.V J
      // 0d4: iload 13
      // 0d6: iload 14
      // 0d8: invokestatic org/lwjgl/glfw/GLFW.glfwSetWindowPos (JII)V
      // 0db: aload 0
      // 0dc: lload 8
      // 0de: bipush 1
      // 0df: anewarray 4
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: ldc2_w 8542523229155896179
      // 0ee: lload 2
      // 0ef: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: istore 15
      // 0f6: aload 10
      // 0f8: aload 0
      // 0f9: lload 6
      // 0fb: bipush 1
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: ldc2_w 8541449923271660802
      // 10b: lload 2
      // 10c: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: istore 16
      // 113: ifnonnull 16d
      // 116: iload 15
      // 118: aload 0
      // 119: getfield a/CEd.K I
      // 11c: if_icmpne 154
      // 11f: goto 12c
      // 122: ldc2_w 8540972398862409537
      // 125: lload 2
      // 126: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: iload 16
      // 12e: aload 10
      // 130: ifnonnull 190
      // 133: goto 140
      // 136: ldc2_w 8540972398862409537
      // 139: lload 2
      // 13a: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 0
      // 141: getfield a/CEd.g I
      // 144: if_icmpeq 178
      // 147: goto 154
      // 14a: ldc2_w 8540972398862409537
      // 14d: lload 2
      // 14e: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 0
      // 155: iload 15
      // 157: putfield a/CEd.K I
      // 15a: aload 0
      // 15b: iload 16
      // 15d: putfield a/CEd.g I
      // 160: goto 16d
      // 163: ldc2_w 8540972398862409537
      // 166: lload 2
      // 167: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 0
      // 16e: getfield a/CEd.V J
      // 171: iload 15
      // 173: iload 16
      // 175: invokestatic org/lwjgl/glfw/GLFW.glfwSetWindowSize (JII)V
      // 178: aload 0
      // 179: aload 10
      // 17b: ifnonnull 194
      // 17e: getfield a/CEd.C J
      // 181: lconst_0
      // 182: lcmp
      // 183: goto 190
      // 186: ldc2_w 8540972398862409537
      // 189: lload 2
      // 18a: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: ifeq 19b
      // 193: aload 0
      // 194: getfield a/CEd.C J
      // 197: invokestatic a/CJ8.Y (J)Z
      // 19a: pop
      // 19b: return
      // try (68 -> 73): 74 a/Pl
      // try (69 -> 81): 82 a/Pl
      // try (78 -> 89): 90 a/Pl
      // try (86 -> 100): 101 a/Pl
      // try (141 -> 146): 147 a/Pl
      // try (142 -> 154): 155 a/Pl
      // try (151 -> 162): 163 a/Pl
      // try (159 -> 173): 174 a/Pl
      // try (183 -> 189): 190 a/Pl
   }

   boolean L(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var4 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      long var5 = ((long)var2 << 48 | (long)var4 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      return b<"ä">(this.y, 3331952049805650295L, var5);
   }

   boolean r(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"ä">(this.y, (GpuTextureView)var1[1], -8695884611886208694L, var2);
   }

   void k(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast com/mojang/blaze3d/systems/GpuSurface
      // 12: astore 3
      // 13: pop
      // 14: getstatic a/CEd.a J
      // 17: lload 4
      // 19: lxor
      // 1a: lstore 4
      // 1c: lload 4
      // 1e: dup2
      // 1f: ldc2_w 13863671209664
      // 22: lxor
      // 23: lstore 6
      // 25: dup2
      // 26: ldc2_w 23462038843549
      // 29: lxor
      // 2a: lstore 8
      // 2c: dup2
      // 2d: ldc2_w 88109274822640
      // 30: lxor
      // 31: lstore 10
      // 33: pop2
      // 34: ldc2_w 4793329499694553763
      // 37: lload 4
      // 39: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: astore 12
      // 40: aload 0
      // 41: aload 12
      // 43: ifnonnull 9d
      // 46: lload 6
      // 48: bipush 1
      // 49: anewarray 4
      // 4c: dup_x2
      // 4d: dup_x2
      // 4e: pop
      // 4f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52: bipush 0
      // 53: swap
      // 54: aastore
      // 55: ldc2_w 4793619227027160585
      // 58: lload 4
      // 5a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ifne 9c
      // 62: goto 70
      // 65: ldc2_w 4794908002586667852
      // 68: lload 4
      // 6a: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: lload 8
      // 73: aload 3
      // 74: bipush 2
      // 75: anewarray 4
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 1
      // 7b: swap
      // 7c: aastore
      // 7d: dup_x2
      // 7e: dup_x2
      // 7f: pop
      // 80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: ldc2_w 4792223472527239323
      // 89: lload 4
      // 8b: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: return
      // 91: ldc2_w 4794908002586667852
      // 94: lload 4
      // 96: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: aload 0
      // 9d: aload 12
      // 9f: ifnonnull d6
      // a2: getfield a/CEd.y La/yn;
      // a5: aload 3
      // a6: aload 1
      // a7: bipush 1
      // a8: aaload
      // a9: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // ac: ldc2_w 4794795004192238705
      // af: lload 4
      // b1: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: ifeq ef
      // b9: goto c7
      // bc: ldc2_w 4794908002586667852
      // bf: lload 4
      // c1: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: aload 0
      // c8: goto d6
      // cb: ldc2_w 4794908002586667852
      // ce: lload 4
      // d0: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: lload 10
      // d8: bipush 1
      // d9: anewarray 4
      // dc: dup_x2
      // dd: dup_x2
      // de: pop
      // df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e2: bipush 0
      // e3: swap
      // e4: aastore
      // e5: ldc2_w 4793988776067409665
      // e8: lload 4
      // ea: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: return
      // try (35 -> 52): 53 a/Pl
      // try (38 -> 78): 78 a/Pl
      // try (83 -> 95): 96 a/Pl
      // try (85 -> 101): 102 a/Pl
   }

   void o(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CEd.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4551720472033601293
      // 15: lload 2
      // 16: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 0
      // 1e: aload 5
      // 20: ifnonnull 4c
      // 23: getfield a/CEd.y La/yn;
      // 26: lload 2
      // 27: ldc2_w 7841299261248084934
      // 2a: lcmp
      // 2b: ifge 5b
      // 2e: ifnull 58
      // 31: goto 3e
      // 34: ldc2_w -4550123276097378020
      // 37: lload 2
      // 38: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 4c
      // 42: ldc2_w -4550123276097378020
      // 45: lload 2
      // 46: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: getfield a/CEd.y La/yn;
      // 4f: ldc2_w -4552010243685313382
      // 52: lload 2
      // 53: invokedynamic ä (Ljava/lang/Object;JJ)V bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 1
      // 59: bipush 1
      // 5a: aaload
      // 5b: checkcast com/mojang/blaze3d/systems/GpuSurface
      // 5e: invokevirtual com/mojang/blaze3d/systems/GpuSurface.present ()V
      // 61: return
      // try (16 -> 25): 26 a/Pl
      // try (19 -> 31): 32 a/Pl
   }

   void x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CEd.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 118155147543781
      // 17: lxor
      // 18: dup2
      // 19: bipush 56
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 4
      // 1f: dup2
      // 20: bipush 8
      // 22: lshl
      // 23: bipush 32
      // 25: lushr
      // 26: l2i
      // 27: istore 5
      // 29: dup2
      // 2a: bipush 40
      // 2c: lshl
      // 2d: bipush 40
      // 2f: lushr
      // 30: l2i
      // 31: istore 6
      // 33: pop2
      // 34: pop2
      // 35: ldc2_w 7730799272908616559
      // 38: lload 2
      // 39: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: astore 7
      // 40: aload 0
      // 41: aload 7
      // 43: ifnonnull 74
      // 46: getfield a/CEd.V J
      // 49: lconst_0
      // 4a: lcmp
      // 4b: ifne 66
      // 4e: goto 5b
      // 51: ldc2_w 7730125701113315968
      // 54: lload 2
      // 55: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: return
      // 5c: ldc2_w 7730125701113315968
      // 5f: lload 2
      // 60: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: getfield a/CEd.y La/yn;
      // 6a: ldc2_w 7730625221904504260
      // 6d: lload 2
      // 6e: invokedynamic ä (Ljava/lang/Object;JJ)V bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 0
      // 74: iload 4
      // 76: i2b
      // 77: iload 5
      // 79: iload 6
      // 7b: bipush 3
      // 7c: anewarray 4
      // 7f: dup_x1
      // 80: swap
      // 81: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 84: bipush 2
      // 85: swap
      // 86: aastore
      // 87: dup_x1
      // 88: swap
      // 89: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8c: bipush 1
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 94: bipush 0
      // 95: swap
      // 96: aastore
      // 97: invokevirtual a/CEd.f ([Ljava/lang/Object;)V
      // 9a: goto c9
      // 9d: astore 8
      // 9f: aload 0
      // a0: iload 4
      // a2: i2b
      // a3: iload 5
      // a5: iload 6
      // a7: bipush 3
      // a8: anewarray 4
      // ab: dup_x1
      // ac: swap
      // ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b0: bipush 2
      // b1: swap
      // b2: aastore
      // b3: dup_x1
      // b4: swap
      // b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b8: bipush 1
      // b9: swap
      // ba: aastore
      // bb: dup_x1
      // bc: swap
      // bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c0: bipush 0
      // c1: swap
      // c2: aastore
      // c3: invokevirtual a/CEd.f ([Ljava/lang/Object;)V
      // c6: aload 8
      // c8: athrow
      // c9: return
      // try (44 -> 54): 54 a/Pl
      // try (41 -> 48): 49 a/Pl
      // try (58 -> 63): 90 null
   }

   private native void f(Object[] var1);

   void B(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CEd.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 2050641093913183315
      // 15: lload 2
      // 16: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 42
      // 23: getfield a/CEd.U Z
      // 26: ifne 41
      // 29: goto 36
      // 2c: ldc2_w 2052211592063972796
      // 2f: lload 2
      // 30: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w 2052211592063972796
      // 3a: lload 2
      // 3b: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: aload 4
      // 44: ifnonnull 94
      // 47: getfield a/CEd.C J
      // 4a: lconst_0
      // 4b: lcmp
      // 4c: ifeq 86
      // 4f: goto 5c
      // 52: ldc2_w 2052211592063972796
      // 55: lload 2
      // 56: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: aload 4
      // 5f: ifnonnull 9b
      // 62: goto 6f
      // 65: ldc2_w 2052211592063972796
      // 68: lload 2
      // 69: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: getfield a/CEd.C J
      // 72: bipush 0
      // 73: invokestatic a/CJ8.z (JZ)Z
      // 76: ifne 9a
      // 79: goto 86
      // 7c: ldc2_w 2052211592063972796
      // 7f: lload 2
      // 80: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: goto 94
      // 8a: ldc2_w 2052211592063972796
      // 8d: lload 2
      // 8e: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: getfield a/CEd.V J
      // 97: invokestatic org/lwjgl/glfw/GLFW.glfwHideWindow (J)V
      // 9a: aload 0
      // 9b: sipush 26332
      // 9e: ldc2_w 3588987947361217450
      // a1: lload 2
      // a2: lxor
      // a3: invokedynamic k (IJ)I bsm=a/CEd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: putfield a/CEd.U Z
      // ab: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 27 a/Pl
      // try (32 -> 38): 39 a/Pl
      // try (34 -> 46): 47 a/Pl
      // try (43 -> 55): 56 a/Pl
      // try (51 -> 61): 62 a/Pl
   }

   private native yn X(Object[] var1);

   private int x(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return Math.max(1, b<"Á">(-4174409007486224618L, var2).getWindow().getScreenWidth() + this.u * 2);
   }

   private int Q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return Math.max(1, b<"Á">(5353246614488628045L, var2).getWindow().getScreenHeight() + this.u * 2);
   }

   private boolean E(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/CEd.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 127922398370152
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -9121907632199886514
      // 01e: lload 2
      // 01f: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: lload 4
      // 027: bipush 1
      // 028: anewarray 4
      // 02b: dup_x2
      // 02c: dup_x2
      // 02d: pop
      // 02e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 031: bipush 0
      // 032: swap
      // 033: aastore
      // 034: ldc2_w -9120896993298299780
      // 037: lload 2
      // 038: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: lstore 7
      // 03f: astore 6
      // 041: lload 7
      // 043: aload 6
      // 045: ifnonnull 069
      // 048: lconst_0
      // 049: lcmp
      // 04a: ifeq 115
      // 04d: goto 05a
      // 050: ldc2_w -9122104874683078495
      // 053: lload 2
      // 054: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: lload 7
      // 05c: goto 069
      // 05f: ldc2_w -9122104874683078495
      // 062: lload 2
      // 063: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: sipush 21207
      // 06c: lload 2
      // 06d: lconst_1
      // 06e: lcmp
      // 06f: iflt 0b0
      // 072: ldc2_w 3064544098632729268
      // 075: lload 2
      // 076: lxor
      // 077: invokedynamic k (IJ)I bsm=a/CEd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 6
      // 07e: ifnonnull 0b0
      // 081: invokestatic org/lwjgl/glfw/GLFW.glfwGetWindowAttrib (JI)I
      // 084: ifne 115
      // 087: goto 094
      // 08a: ldc2_w -9122104874683078495
      // 08d: lload 2
      // 08e: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: lload 7
      // 096: sipush 29822
      // 099: ldc2_w 6977293761305453595
      // 09c: lload 2
      // 09d: lxor
      // 09e: invokedynamic k (IJ)I bsm=a/CEd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: goto 0b0
      // 0a6: ldc2_w -9122104874683078495
      // 0a9: lload 2
      // 0aa: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: invokestatic org/lwjgl/glfw/GLFW.glfwGetWindowAttrib (JI)I
      // 0b3: lload 2
      // 0b4: lconst_1
      // 0b5: lcmp
      // 0b6: ifle 0ee
      // 0b9: aload 6
      // 0bb: ifnonnull 0ee
      // 0be: bipush 1
      // 0bf: if_icmpne 115
      // 0c2: goto 0cf
      // 0c5: ldc2_w -9122104874683078495
      // 0c8: lload 2
      // 0c9: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: lload 7
      // 0d1: sipush 4593
      // 0d4: ldc2_w 3243735032407671191
      // 0d7: lload 2
      // 0d8: lxor
      // 0d9: invokedynamic k (IJ)I bsm=a/CEd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: invokestatic org/lwjgl/glfw/GLFW.glfwGetWindowAttrib (JI)I
      // 0e1: goto 0ee
      // 0e4: ldc2_w -9122104874683078495
      // 0e7: lload 2
      // 0e8: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 6
      // 0f0: ifnonnull 112
      // 0f3: bipush 1
      // 0f4: if_icmpne 115
      // 0f7: goto 104
      // 0fa: ldc2_w -9122104874683078495
      // 0fd: lload 2
      // 0fe: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: bipush 1
      // 105: goto 112
      // 108: ldc2_w -9122104874683078495
      // 10b: lload 2
      // 10c: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: goto 116
      // 115: bipush 0
      // 116: ireturn
      // try (37 -> 43): 44 a/Pl
      // try (40 -> 49): 50 a/Pl
      // try (54 -> 67): 68 a/Pl
      // try (65 -> 78): 79 a/Pl
      // try (83 -> 92): 93 a/Pl
      // try (90 -> 104): 105 a/Pl
      // try (109 -> 113): 114 a/Pl
      // try (111 -> 119): 120 a/Pl
   }

   private void b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CEd.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8667090428586418274
      // 15: lload 2
      // 16: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 42
      // 23: getfield a/CEd.U Z
      // 26: ifeq 41
      // 29: goto 36
      // 2c: ldc2_w -8667191188928729487
      // 2f: lload 2
      // 30: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -8667191188928729487
      // 3a: lload 2
      // 3b: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: aload 4
      // 44: ifnonnull 94
      // 47: getfield a/CEd.C J
      // 4a: lconst_0
      // 4b: lcmp
      // 4c: ifeq 86
      // 4f: goto 5c
      // 52: ldc2_w -8667191188928729487
      // 55: lload 2
      // 56: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: aload 4
      // 5f: ifnonnull 9b
      // 62: goto 6f
      // 65: ldc2_w -8667191188928729487
      // 68: lload 2
      // 69: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: getfield a/CEd.C J
      // 72: bipush 1
      // 73: invokestatic a/CJ8.z (JZ)Z
      // 76: ifne 9a
      // 79: goto 86
      // 7c: ldc2_w -8667191188928729487
      // 7f: lload 2
      // 80: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: goto 94
      // 8a: ldc2_w -8667191188928729487
      // 8d: lload 2
      // 8e: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: getfield a/CEd.V J
      // 97: invokestatic org/lwjgl/glfw/GLFW.glfwShowWindow (J)V
      // 9a: aload 0
      // 9b: sipush 28835
      // 9e: ldc2_w 8091639623474488858
      // a1: lload 2
      // a2: lxor
      // a3: invokedynamic k (IJ)I bsm=a/CEd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: putfield a/CEd.U Z
      // ab: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 27 a/Pl
      // try (32 -> 38): 39 a/Pl
      // try (34 -> 46): 47 a/Pl
      // try (43 -> 55): 56 a/Pl
      // try (51 -> 61): 62 a/Pl
   }

   private long S(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"Á">(-6139301207994344501L, var2).getWindow().handle;
   }

   static {
      Loader.initClass(CEd.class);
      _d304edb04d0901e102ead5836403f904();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, CEd.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
         throw new RuntimeException("a/CEd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native void _d304edb04d0901e102ead5836403f904();
}
