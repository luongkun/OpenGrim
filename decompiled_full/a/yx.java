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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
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

public class yx implements Iterable<vB> {
   private final AY v;
   private final List<vB> q = new ArrayList<>();
   private final List<vB> I = Collections.unmodifiableList(this.q);
   private static boolean k;
   private static final long a = odd.YC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[13];
   private static final String[] f = new String[13];

   public yx(AY var1) {
      this.v = var1;
   }

   public boolean n() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yx.a J
      // 03: ldc2_w 62531709308434
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 454377087491700576
      // 0b: lload 1
      // 0c: invokedynamic õ (JJ)Z bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/yx.v La/AY;
      // 16: iload 3
      // 17: ifeq 3e
      // 1a: invokevirtual a/AY.U ()La/xr;
      // 1d: ifnull 5c
      // 20: goto 2d
      // 23: ldc2_w 454364835686461491
      // 26: lload 1
      // 27: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: getfield a/yx.v La/AY;
      // 31: goto 3e
      // 34: ldc2_w 454364835686461491
      // 37: lload 1
      // 38: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: invokevirtual a/AY.U ()La/xr;
      // 41: invokevirtual a/xr.G ()Z
      // 44: iload 3
      // 45: ifeq 59
      // 48: ifeq 5c
      // 4b: goto 58
      // 4e: ldc2_w 454364835686461491
      // 51: lload 1
      // 52: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: bipush 1
      // 59: goto 5d
      // 5c: bipush 0
      // 5d: ireturn
      // try (8 -> 14): 15 java/lang/RuntimeException
      // try (12 -> 21): 22 java/lang/RuntimeException
      // try (26 -> 31): 32 java/lang/RuntimeException
   }

   public List<vB> J() {
      return this.I;
   }

   public boolean A() {
      return this.q.isEmpty();
   }

   public boolean P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yx.a J
      // 03: ldc2_w 23011737256717
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3796136741229151617
      // 0b: lload 1
      // 0c: invokedynamic õ (JJ)Z bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/yx.q Ljava/util/List;
      // 16: invokeinterface java/util/List.size ()I 1
      // 1b: iload 3
      // 1c: ifeq 4a
      // 1f: sipush 31385
      // 22: ldc2_w 3381176536243398398
      // 25: lload 1
      // 26: lxor
      // 27: invokedynamic z (IJ)I bsm=a/yx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: if_icmpge 4d
      // 2f: goto 3c
      // 32: ldc2_w -3796228427582014164
      // 35: lload 1
      // 36: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: bipush 1
      // 3d: goto 4a
      // 40: ldc2_w -3796228427582014164
      // 43: lload 1
      // 44: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: goto 4e
      // 4d: bipush 0
      // 4e: ldc2_w -3796109998172011997
      // 51: lload 1
      // 52: invokedynamic õ (JJ)Z bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ifeq 83
      // 5a: iload 3
      // 5b: ifeq 79
      // 5e: goto 6b
      // 61: ldc2_w -3796228427582014164
      // 64: lload 1
      // 65: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: bipush 0
      // 6c: goto 7a
      // 6f: ldc2_w -3796228427582014164
      // 72: lload 1
      // 73: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: bipush 1
      // 7a: ldc2_w -3795971540767941048
      // 7d: lload 1
      // 7e: invokedynamic õ (ZJJ)V bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: ireturn
      // try (8 -> 19): 20 java/lang/RuntimeException
      // try (13 -> 25): 26 java/lang/RuntimeException
      // try (32 -> 38): 39 java/lang/RuntimeException
      // try (36 -> 45): 45 java/lang/RuntimeException
   }

   public vB E(cS var1) {
      try {
         if (!this.P()) {
            return null;
         }
      } catch (RuntimeException var3) {
         throw a(var3);
      }

      vB var2 = new vB(var1);
      this.q.add(var2);
      v4.b();
      return var2;
   }

   public void s(vB var1) {
      try {
         if (this.q.remove(var1)) {
            v4.b();
         }
      } catch (RuntimeException var2) {
         throw a(var2);
      }
   }

   public void O() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yx.a J
      // 03: ldc2_w 102363113441056
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3495883701175894446
      // 0b: lload 1
      // 0c: invokedynamic õ (JJ)Z bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 3b
      // 17: getfield a/yx.q Ljava/util/List;
      // 1a: invokeinterface java/util/List.isEmpty ()Z 1
      // 1f: ifeq 3a
      // 22: goto 2f
      // 25: ldc2_w -3495814004770277119
      // 28: lload 1
      // 29: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: return
      // 30: ldc2_w -3495814004770277119
      // 33: lload 1
      // 34: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: getfield a/yx.q Ljava/util/List;
      // 3e: invokeinterface java/util/List.clear ()V 1
      // 43: invokestatic a/v4.b ()V
      // 46: return
      // try (8 -> 14): 15 java/lang/RuntimeException
      // try (11 -> 20): 20 java/lang/RuntimeException
   }

   public CJG y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yx.a J
      // 003: ldc2_w 37771206866243
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4404093752138436328
      // 00b: lload 1
      // 00c: invokedynamic õ (JJ)Z bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: invokevirtual a/yx.n ()Z
      // 016: dup
      // 017: istore 7
      // 019: iload 3
      // 01a: ifne 084
      // 01d: ifeq 074
      // 020: goto 02d
      // 023: ldc2_w 4404275159155411810
      // 026: lload 1
      // 027: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: athrow
      // 02d: iload 7
      // 02f: sipush 18671
      // 032: ldc2_w 160300913530708679
      // 035: lload 1
      // 036: lxor
      // 037: invokedynamic z (IJ)I bsm=a/yx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ixor
      // 03d: istore 8
      // 03f: iload 3
      // 040: ifeq 175
      // 043: ldc2_w 4403651454955070902
      // 046: lload 1
      // 047: invokedynamic õ (JJ)Z bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ifeq 06a
      // 04f: goto 05c
      // 052: ldc2_w 4404275159155411810
      // 055: lload 1
      // 056: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: bipush 0
      // 05d: goto 06b
      // 060: ldc2_w 4404275159155411810
      // 063: lload 1
      // 064: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: bipush 1
      // 06b: ldc2_w 4403560979849039795
      // 06e: lload 1
      // 06f: invokedynamic õ (ZJJ)V bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: iload 7
      // 076: sipush 5224
      // 079: ldc2_w 1388656481946172999
      // 07c: lload 1
      // 07d: lxor
      // 07e: invokedynamic z (IJ)I bsm=a/yx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ixor
      // 084: istore 8
      // 086: iload 3
      // 087: ifeq 175
      // 08a: aload 0
      // 08b: getfield a/yx.q Ljava/util/List;
      // 08e: invokeinterface java/util/List.isEmpty ()Z 1
      // 093: iload 3
      // 094: ifne 0dd
      // 097: goto 0a4
      // 09a: ldc2_w 4404275159155411810
      // 09d: lload 1
      // 09e: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: dup
      // 0a5: istore 7
      // 0a7: ifeq 0c0
      // 0aa: iload 7
      // 0ac: sipush 4829
      // 0af: ldc2_w 6611929628544137463
      // 0b2: lload 1
      // 0b3: lxor
      // 0b4: invokedynamic z (IJ)I bsm=a/yx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ixor
      // 0ba: istore 8
      // 0bc: iload 3
      // 0bd: ifeq 175
      // 0c0: iload 7
      // 0c2: sipush 21839
      // 0c5: ldc2_w 7675008632142937956
      // 0c8: lload 1
      // 0c9: lxor
      // 0ca: invokedynamic z (IJ)I bsm=a/yx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ixor
      // 0d0: goto 0dd
      // 0d3: ldc2_w 4404275159155411810
      // 0d6: lload 1
      // 0d7: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: istore 8
      // 0df: iload 3
      // 0e0: ifeq 175
      // 0e3: aconst_null
      // 0e4: areturn
      // 0e5: new a/CJG
      // 0e8: dup
      // 0e9: invokespecial a/CJG.<init> ()V
      // 0ec: astore 4
      // 0ee: aload 0
      // 0ef: getfield a/yx.q Ljava/util/List;
      // 0f2: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0f7: astore 5
      // 0f9: aload 5
      // 0fb: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 100: ifeq 172
      // 103: aload 5
      // 105: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 10a: checkcast a/vB
      // 10d: astore 6
      // 10f: iload 3
      // 110: ifne 16e
      // 113: aload 4
      // 115: iload 3
      // 116: ifne 174
      // 119: goto 126
      // 11c: ldc2_w 4404275159155411810
      // 11f: lload 1
      // 120: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: invokevirtual a/CJG.G ()I
      // 129: sipush 31385
      // 12c: ldc2_w 3381196797264171184
      // 12f: lload 1
      // 130: lxor
      // 131: invokedynamic z (IJ)I bsm=a/yx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: if_icmplt 157
      // 139: goto 146
      // 13c: ldc2_w 4404275159155411810
      // 13f: lload 1
      // 140: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: iload 3
      // 147: ifeq 172
      // 14a: goto 157
      // 14d: ldc2_w 4404275159155411810
      // 150: lload 1
      // 151: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 4
      // 159: aload 6
      // 15b: invokevirtual a/vB.O ()La/C0E;
      // 15e: invokevirtual a/CJG.e (La/CJQ;)V
      // 161: goto 16e
      // 164: ldc2_w 4404275159155411810
      // 167: lload 1
      // 168: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: iload 3
      // 16f: ifeq 0f9
      // 172: aload 4
      // 174: areturn
      // 175: iload 8
      // 177: iload 7
      // 179: ixor
      // 17a: sipush 4829
      // 17d: ldc2_w 6611929628544137463
      // 180: lload 1
      // 181: lxor
      // 182: invokedynamic z (IJ)I bsm=a/yx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ixor
      // 188: tableswitch 32 0 3 -165 -163 -165 -254
      // 1a8: aconst_null
      // 1a9: athrow
      // try (12 -> 15): 16 java/lang/RuntimeException
      // try (28 -> 34): 35 java/lang/RuntimeException
      // try (30 -> 41): 41 java/lang/RuntimeException
      // try (57 -> 64): 65 java/lang/RuntimeException
      // try (80 -> 89): 90 java/lang/RuntimeException
      // try (114 -> 119): 120 java/lang/RuntimeException
      // try (116 -> 131): 132 java/lang/RuntimeException
      // try (124 -> 138): 139 java/lang/RuntimeException
      // try (136 -> 147): 148 java/lang/RuntimeException
   }

   public void W(CJQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yx.a J
      // 003: ldc2_w 68168664537898
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3208985938073198463
      // 00b: lload 2
      // 00c: invokedynamic õ (JJ)Z bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: invokevirtual a/yx.n ()Z
      // 017: ifeq 056
      // 01a: aload 1
      // 01b: iload 4
      // 01d: ifne 03e
      // 020: goto 02d
      // 023: ldc2_w -3209308098856491765
      // 026: lload 2
      // 027: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: athrow
      // 02d: ifnull 056
      // 030: goto 03d
      // 033: ldc2_w -3209308098856491765
      // 036: lload 2
      // 037: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 1
      // 03e: iload 4
      // 040: ifne 062
      // 043: invokevirtual a/CJQ.G ()Z
      // 046: ifne 061
      // 049: goto 056
      // 04c: ldc2_w -3209308098856491765
      // 04f: lload 2
      // 050: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: return
      // 057: ldc2_w -3209308098856491765
      // 05a: lload 2
      // 05b: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 1
      // 062: invokevirtual a/CJQ.n ()La/CJG;
      // 065: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 068: astore 5
      // 06a: aload 5
      // 06c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 071: ifeq 103
      // 074: aload 5
      // 076: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 07b: checkcast a/CJQ
      // 07e: astore 6
      // 080: aload 0
      // 081: invokevirtual a/yx.P ()Z
      // 084: iload 4
      // 086: ifne 0bd
      // 089: ifne 0ab
      // 08c: goto 099
      // 08f: ldc2_w -3209308098856491765
      // 092: lload 2
      // 093: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: iload 4
      // 09b: ifeq 103
      // 09e: goto 0ab
      // 0a1: ldc2_w -3209308098856491765
      // 0a4: lload 2
      // 0a5: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 6
      // 0ad: invokevirtual a/CJQ.p ()Z
      // 0b0: goto 0bd
      // 0b3: ldc2_w -3209308098856491765
      // 0b6: lload 2
      // 0b7: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: iload 4
      // 0bf: ifne 0f5
      // 0c2: ifne 0e4
      // 0c5: goto 0d2
      // 0c8: ldc2_w -3209308098856491765
      // 0cb: lload 2
      // 0cc: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: iload 4
      // 0d4: ifeq 06a
      // 0d7: goto 0e4
      // 0da: ldc2_w -3209308098856491765
      // 0dd: lload 2
      // 0de: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: getfield a/yx.q Ljava/util/List;
      // 0e8: aload 6
      // 0ea: invokevirtual a/CJQ.e ()La/C0E;
      // 0ed: invokestatic a/vB.M (La/C0E;)La/vB;
      // 0f0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f5: pop
      // 0f6: invokestatic a/v4.b ()V
      // 0f9: goto 0fe
      // 0fc: astore 7
      // 0fe: iload 4
      // 100: ifeq 06a
      // 103: return
      // try (77 -> 85): 86 java/lang/RuntimeException
      // try (75 -> 78): 79 java/lang/RuntimeException
      // try (61 -> 70): 71 java/lang/RuntimeException
      // try (55 -> 63): 64 java/lang/RuntimeException
      // try (51 -> 56): 57 java/lang/RuntimeException
      // try (28 -> 36): 36 java/lang/RuntimeException
      // try (26 -> 30): 31 java/lang/RuntimeException
      // try (11 -> 20): 21 java/lang/RuntimeException
      // try (8 -> 14): 15 java/lang/RuntimeException
      // try (90 -> 98): 99 java/lang/RuntimeException
   }

   @Override
   public Iterator<vB> iterator() {
      return this.I.iterator();
   }

   public static void K(boolean var0) {
      k = var0;
   }

   public static boolean f() {
      return k;
   }

   public static boolean j() {
      boolean var0 = f();
      return !var0;
   }

   static {
      long var11 = a ^ 101390924181122L;
      a();
      b<"õ">(false, -1810808626799905849L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "7\u0092\u0096\u008c3\u009c\u008f)Õ\u0098\u0018±\u0015r\t;Z\u009f[x\u008f\u009a\rh";
      int var5 = "7\u0092\u0096\u008c3\u009c\u008f)Õ\u0098\u0018±\u0015r\t;Z\u009f[x\u008f\u009a\rh".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "Úx*Ò@\u001e\u0080àm¡\u0093\u0006;¿\u00042";
                  var5 = "Úx*Ò@\u001e\u0080àm¡\u0093\u0006;¿\u00042".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22326;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = b[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/yx", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/yx" + " : " + var1 + " : " + var2.toString(), var5);
      }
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
         case 0 -> 28;
         case 1 -> 21;
         case 2 -> 41;
         case 3 -> 3;
         case 4 -> 25;
         case 5 -> 1;
         case 6 -> 34;
         case 7 -> 19;
         case 8 -> 53;
         case 9 -> 40;
         case 10 -> 47;
         case 11 -> 61;
         case 12 -> 32;
         case 13 -> 49;
         case 14 -> 13;
         case 15 -> 45;
         case 16 -> 56;
         case 17 -> 35;
         case 18 -> 14;
         case 19 -> 26;
         case 20 -> 46;
         case 21 -> 18;
         case 22 -> 22;
         case 23 -> 63;
         case 24 -> 31;
         case 25 -> 2;
         case 26 -> 52;
         case 27 -> 17;
         case 28 -> 24;
         case 29 -> 55;
         case 30 -> 7;
         case 31 -> 38;
         case 32 -> 59;
         case 33 -> 62;
         case 34 -> 50;
         case 35 -> 57;
         case 36 -> 0;
         case 37 -> 8;
         case 38 -> 6;
         case 39 -> 48;
         case 40 -> 43;
         case 41 -> 20;
         case 42 -> 39;
         case 43 -> 30;
         case 44 -> 4;
         case 45 -> 58;
         case 46 -> 29;
         case 47 -> 23;
         case 48 -> 27;
         case 49 -> 60;
         case 50 -> 12;
         case 51 -> 51;
         case 52 -> 11;
         case 53 -> 10;
         case 54 -> 16;
         case 55 -> 54;
         case 56 -> 36;
         case 57 -> 5;
         case 58 -> 42;
         case 59 -> 15;
         case 60 -> 9;
         case 61 -> 33;
         case 62 -> 44;
         default -> 37;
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

   private static void a() {
      e[0] = "\u0018\u0018nn";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = ",B!}";
      e[4] = "\u001e$\u0002\u0017a1\u0015+\u0013X\u001d(\u001a1\u001d\u001b*\u0018\f&\u0011\u0006;4\u001b+";
      e[5] = "7\u007fq4 3<p`{A=7{d!";
      e[6] = "Py}HN\u0015\u0015z=\u001b!bj7?R\u001bS\u000f%}V!";
      e[7] = ";u\u0003-\\2~vC~3t\u0001;A7\ttd)\u0003335s,E+H<ouAO";
      e[8] = "aKTKT\u0015e\f\u0006&G\u007fsNB\u001c]\u001aa\fF&";
      e[9] = "k\n\u001a@T\"oMH-LH1\n\u001b\u001cKx;L\u001bL%rw\u0019EC\u0015x1\u0019\u0015-";
      e[10] = "TEb\u000b\t\u0003P\u00020f;iF@t\\\u0000\fT\u0002pfA\u001bQDh\u001dH\u0007\b@\f";
      e[11] = "\r%\u0014maRH&T>\u000e\f7kVw4\u0014Ry\u0014s\u000e";
      e[12] = "e\u000e\u000bp+\u0002aIY\u001d4hw\u000b\u001d'\"\reI\u0019\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, yx.class.getClassLoader());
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
            var12 = b(408654930727799L, 0L);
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
            var23 = b(408654930727799L, 0L);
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
            var23 = b(408654930727799L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'A' && var8 != 246 && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("a/yx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
