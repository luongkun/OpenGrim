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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class t3 {
   private static final vQ f;
   private static final vQ D;
   private static final vQ v;
   private final tl o;
   private final A1 m;
   private final vZ O;
   private @Nullable Cl z;
   private final Le S;
   private final Le l;
   private final CFd y;
   private final CFd J;
   private final CFd W;
   private final CFd V;
   private final CFd p;
   private final CFd c;
   private final Ln X;
   private static final long a = odd.Nw(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[68];
   private static final String[] d = new String[68];

   public t3(pd var1) {
      long var2 = a ^ 134652040868328L;
      super();
      this.o = new tl();
      this.m = new A1(this.o);
      this.O = new vZ(a<"N">(-8847570046265282221L, var2));
      TW var4 = a<"w">(var1, -8847855788777707377L, var2);
      CFM var5 = a<"w">(var1, -8848874050659431213L, var2);
      this.S = a<"ÿ">(this.m, a<"w">(var4, -8848271395334980849L, var2), a<"N">(-8846458179818964825L, var2), this.O, -8849480896090941993L, var2);
      this.l = a<"ÿ">(this.m, a<"w">(var4, -8848987910177016222L, var2), a<"N">(-8846310355795337716L, var2), this.O, -8849480896090941993L, var2);
      this.y = a<"ÿ">(this.m, a<"w">(var1, -8848519409809885324L, var2), this.O, -8847508649528758254L, var2);
      this.J = a<"ÿ">(this.m, a<"w">(var1, -8849021661730553239L, var2), this.O, -8847508649528758254L, var2);
      this.W = a<"ÿ">(this.m, a<"w">(var1, -8849205319239570835L, var2), this.O, -8847508649528758254L, var2);
      this.V = a<"ÿ">(this.m, a<"w">(var1, -8847930587929699323L, var2), this.O, -8847508649528758254L, var2);
      this.p = a<"ÿ">(this.m, a<"w">(var1, -8846342802571270892L, var2), this.O, -8847508649528758254L, var2);
      this.c = a<"ÿ">(this.m, a<"w">(var5, -8847987505788631043L, var2), this.O, -8847508649528758254L, var2);
      this.X = a<"ÿ">(this.m, a<"w">(a<"w">(var5, -8848054939010072694L, var2), -8848785542131004233L, var2), this.O, -8848451125071087154L, var2);
   }

   public Cl n(pd param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/t3.a J
      // 003: ldc2_w 36524619319924
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 86494227773380
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 105756941331356
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 59910521807932
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: aload 0
      // 020: getfield a/t3.o La/tl;
      // 023: invokestatic java/lang/System.nanoTime ()J
      // 026: ldc2_w 4515646667312638043
      // 029: lload 2
      // 02a: invokedynamic w (Ljava/lang/Object;JJJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 0
      // 030: getfield a/t3.m La/A1;
      // 033: ldc2_w 4517143202135087584
      // 036: lload 2
      // 037: invokedynamic w (Ljava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: aload 1
      // 03d: ldc2_w 4515493348213052179
      // 040: lload 2
      // 041: invokedynamic w (Ljava/lang/Object;JJ)La/TW; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: astore 10
      // 048: aload 1
      // 049: ldc2_w 4516583348933523279
      // 04c: lload 2
      // 04d: invokedynamic w (Ljava/lang/Object;JJ)La/CFM; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 11
      // 054: aload 0
      // 055: getfield a/t3.S La/Le;
      // 058: aload 10
      // 05a: ldc2_w 4515134899659423891
      // 05d: lload 2
      // 05e: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: getstatic a/t3.f La/vQ;
      // 066: ldc2_w 4515441900503320514
      // 069: lload 2
      // 06a: invokedynamic w (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: aload 0
      // 070: getfield a/t3.l La/Le;
      // 073: aload 10
      // 075: ldc2_w 4516634535886687742
      // 078: lload 2
      // 079: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: getstatic a/t3.f La/vQ;
      // 081: ldc2_w 4515441900503320514
      // 084: lload 2
      // 085: invokedynamic w (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: getfield a/t3.y La/CFd;
      // 08e: aload 1
      // 08f: ldc2_w 4517080969181940968
      // 092: lload 2
      // 093: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: getstatic a/t3.D La/vQ;
      // 09b: ldc2_w 4515625272889125154
      // 09e: lload 2
      // 09f: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 0
      // 0a5: getfield a/t3.J La/CFd;
      // 0a8: aload 1
      // 0a9: ldc2_w 4516458286357543413
      // 0ac: lload 2
      // 0ad: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: getstatic a/t3.D La/vQ;
      // 0b5: ldc2_w 4515625272889125154
      // 0b8: lload 2
      // 0b9: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 0
      // 0bf: getfield a/t3.W La/CFd;
      // 0c2: aload 1
      // 0c3: ldc2_w 4516290098804806129
      // 0c6: lload 2
      // 0c7: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: getstatic a/t3.D La/vQ;
      // 0cf: ldc2_w 4515625272889125154
      // 0d2: lload 2
      // 0d3: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 0
      // 0d9: getfield a/t3.V La/CFd;
      // 0dc: aload 1
      // 0dd: ldc2_w 4515295463918184345
      // 0e0: lload 2
      // 0e1: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: getstatic a/t3.D La/vQ;
      // 0e9: ldc2_w 4515625272889125154
      // 0ec: lload 2
      // 0ed: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: aload 0
      // 0f3: getfield a/t3.p La/CFd;
      // 0f6: aload 1
      // 0f7: ldc2_w 4514613814787989128
      // 0fa: lload 2
      // 0fb: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: getstatic a/t3.D La/vQ;
      // 103: ldc2_w 4515625272889125154
      // 106: lload 2
      // 107: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 0
      // 10d: getfield a/t3.c La/CFd;
      // 110: aload 11
      // 112: ldc2_w 4515414373459197025
      // 115: lload 2
      // 116: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: getstatic a/t3.D La/vQ;
      // 11e: ldc2_w 4515625272889125154
      // 121: lload 2
      // 122: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: aload 0
      // 128: getfield a/t3.X La/Ln;
      // 12b: aload 11
      // 12d: ldc2_w 4515210085303862294
      // 130: lload 2
      // 131: invokedynamic w (Ljava/lang/Object;JJ)La/od; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 4516713647381083947
      // 139: lload 2
      // 13a: invokedynamic w (Ljava/lang/Object;JJ)I bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: getstatic a/t3.v La/vQ;
      // 142: ldc2_w 4515266488402758360
      // 145: lload 2
      // 146: invokedynamic w (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: aload 0
      // 14c: getfield a/t3.z La/Cl;
      // 14f: astore 12
      // 151: aload 12
      // 153: ifnull 1fa
      // 156: aload 0
      // 157: aload 12
      // 159: lload 6
      // 15b: bipush 2
      // 15c: anewarray 4
      // 15f: dup_x2
      // 160: dup_x2
      // 161: pop
      // 162: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 165: bipush 1
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: bipush 0
      // 16b: swap
      // 16c: aastore
      // 16d: ldc2_w 4516155546738864349
      // 170: lload 2
      // 171: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ifeq 1fa
      // 179: goto 186
      // 17c: ldc2_w 4516362805688955668
      // 17f: lload 2
      // 180: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 0
      // 187: aload 12
      // 189: lload 4
      // 18b: bipush 2
      // 18c: anewarray 4
      // 18f: dup_x2
      // 190: dup_x2
      // 191: pop
      // 192: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 195: bipush 1
      // 196: swap
      // 197: aastore
      // 198: dup_x1
      // 199: swap
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: ldc2_w 4514934233119333878
      // 1a0: lload 2
      // 1a1: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ifeq 1fa
      // 1a9: goto 1b6
      // 1ac: ldc2_w 4516362805688955668
      // 1af: lload 2
      // 1b0: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: lload 8
      // 1b9: aload 12
      // 1bb: aload 11
      // 1bd: bipush 3
      // 1be: anewarray 4
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 2
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 1
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 0
      // 1d2: swap
      // 1d3: aastore
      // 1d4: ldc2_w 4517343543299562019
      // 1d7: lload 2
      // 1d8: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: ifeq 1fa
      // 1e0: goto 1ed
      // 1e3: ldc2_w 4516362805688955668
      // 1e6: lload 2
      // 1e7: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: aload 12
      // 1ef: areturn
      // 1f0: ldc2_w 4516362805688955668
      // 1f3: lload 2
      // 1f4: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: new a/Cl
      // 1fd: dup
      // 1fe: aload 0
      // 1ff: getfield a/t3.S La/Le;
      // 202: ldc2_w 4517280408224370470
      // 205: lload 2
      // 206: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: aload 0
      // 20c: getfield a/t3.l La/Le;
      // 20f: ldc2_w 4517280408224370470
      // 212: lload 2
      // 213: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: aload 0
      // 219: getfield a/t3.y La/CFd;
      // 21c: ldc2_w 4514746866851048671
      // 21f: lload 2
      // 220: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: aload 0
      // 226: getfield a/t3.J La/CFd;
      // 229: ldc2_w 4514746866851048671
      // 22c: lload 2
      // 22d: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 0
      // 233: getfield a/t3.W La/CFd;
      // 236: ldc2_w 4514746866851048671
      // 239: lload 2
      // 23a: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: aload 0
      // 240: getfield a/t3.V La/CFd;
      // 243: ldc2_w 4514746866851048671
      // 246: lload 2
      // 247: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: aload 0
      // 24d: getfield a/t3.p La/CFd;
      // 250: ldc2_w 4514746866851048671
      // 253: lload 2
      // 254: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: aload 11
      // 25b: ldc2_w 4516545770451131090
      // 25e: lload 2
      // 25f: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: aload 11
      // 266: ldc2_w 4516948569641949566
      // 269: lload 2
      // 26a: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: aload 11
      // 271: ldc2_w 4516862491031896162
      // 274: lload 2
      // 275: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: aload 11
      // 27c: ldc2_w 4516226177163408962
      // 27f: lload 2
      // 280: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: aload 11
      // 287: ldc2_w 4517230573589723798
      // 28a: lload 2
      // 28b: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: aload 11
      // 292: ldc2_w 4516100074799828996
      // 295: lload 2
      // 296: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: aload 0
      // 29c: getfield a/t3.c La/CFd;
      // 29f: ldc2_w 4514746866851048671
      // 2a2: lload 2
      // 2a3: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: aload 0
      // 2a9: getfield a/t3.X La/Ln;
      // 2ac: ldc2_w 4514879352734990182
      // 2af: lload 2
      // 2b0: invokedynamic w (Ljava/lang/Object;JJ)I bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: ldc2_w 4515894115484618586
      // 2b8: lload 2
      // 2b9: invokedynamic ÿ (IJJ)La/od; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: invokespecial a/Cl.<init> (FFLa/pD;La/pD;La/pD;La/pD;La/pD;FFFFFFLa/pD;La/od;)V
      // 2c1: astore 13
      // 2c3: aload 0
      // 2c4: aload 13
      // 2c6: putfield a/t3.z La/Cl;
      // 2c9: aload 13
      // 2cb: areturn
      // try (135 -> 158): 159 a/Pl
      // try (137 -> 184): 185 a/Pl
      // try (163 -> 216): 217 a/Pl
      // try (189 -> 223): 223 a/Pl
   }

   private boolean W(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/Cl
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/t3.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: aload 4
      // 1c: invokevirtual a/Cl.Y8 ()F
      // 1f: aload 0
      // 20: getfield a/t3.S La/Le;
      // 23: ldc2_w 7059549902061752430
      // 26: lload 2
      // 27: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: fcmpl
      // 2d: ifne 61
      // 30: aload 4
      // 32: invokevirtual a/Cl.Yr ()F
      // 35: aload 0
      // 36: getfield a/t3.l La/Le;
      // 39: ldc2_w 7059549902061752430
      // 3c: lload 2
      // 3d: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: fcmpl
      // 43: ifne 61
      // 46: goto 53
      // 49: ldc2_w 7054129782214306908
      // 4c: lload 2
      // 4d: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: bipush 1
      // 54: goto 62
      // 57: ldc2_w 7054129782214306908
      // 5a: lload 2
      // 5b: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 0
      // 62: ireturn
      // try (17 -> 35): 36 a/Pl
      // try (26 -> 42): 42 a/Pl
   }

   private boolean J(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/Cl
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/t3.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: aload 2
      // 1a: invokevirtual a/Cl.Wm ()La/pD;
      // 1d: aload 0
      // 1e: getfield a/t3.y La/CFd;
      // 21: ldc2_w 9058886736366972879
      // 24: lload 3
      // 25: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: if_acmpne e0
      // 2d: aload 2
      // 2e: invokevirtual a/Cl.Wn ()La/pD;
      // 31: aload 0
      // 32: getfield a/t3.J La/CFd;
      // 35: ldc2_w 9058886736366972879
      // 38: lload 3
      // 39: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: if_acmpne e0
      // 41: goto 4e
      // 44: ldc2_w 9060507067733782532
      // 47: lload 3
      // 48: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 2
      // 4f: invokevirtual a/Cl.WQ ()La/pD;
      // 52: aload 0
      // 53: getfield a/t3.W La/CFd;
      // 56: ldc2_w 9058886736366972879
      // 59: lload 3
      // 5a: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: if_acmpne e0
      // 62: goto 6f
      // 65: ldc2_w 9060507067733782532
      // 68: lload 3
      // 69: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 2
      // 70: invokevirtual a/Cl.Wh ()La/pD;
      // 73: aload 0
      // 74: getfield a/t3.V La/CFd;
      // 77: ldc2_w 9058886736366972879
      // 7a: lload 3
      // 7b: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: if_acmpne e0
      // 83: goto 90
      // 86: ldc2_w 9060507067733782532
      // 89: lload 3
      // 8a: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 2
      // 91: invokevirtual a/Cl.Wr ()La/pD;
      // 94: aload 0
      // 95: getfield a/t3.p La/CFd;
      // 98: ldc2_w 9058886736366972879
      // 9b: lload 3
      // 9c: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: if_acmpne e0
      // a4: goto b1
      // a7: ldc2_w 9060507067733782532
      // aa: lload 3
      // ab: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: aload 2
      // b2: invokevirtual a/Cl.WY ()La/pD;
      // b5: aload 0
      // b6: getfield a/t3.c La/CFd;
      // b9: ldc2_w 9058886736366972879
      // bc: lload 3
      // bd: invokedynamic w (Ljava/lang/Object;JJ)La/pD; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: if_acmpne e0
      // c5: goto d2
      // c8: ldc2_w 9060507067733782532
      // cb: lload 3
      // cc: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: athrow
      // d2: bipush 1
      // d3: goto e1
      // d6: ldc2_w 9060507067733782532
      // d9: lload 3
      // da: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: athrow
      // e0: bipush 0
      // e1: ireturn
      // try (17 -> 33): 34 a/Pl
      // try (25 -> 46): 47 a/Pl
      // try (38 -> 59): 60 a/Pl
      // try (51 -> 72): 73 a/Pl
      // try (64 -> 85): 86 a/Pl
      // try (77 -> 92): 92 a/Pl
   }

   private boolean g(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/CFM
      // 011: astore 5
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/Cl
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/t3.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: aload 2
      // 022: invokevirtual a/Cl.YP ()F
      // 025: aload 5
      // 027: ldc2_w 3334279466250553914
      // 02a: lload 3
      // 02b: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: fcmpl
      // 031: ifne 10c
      // 034: aload 2
      // 035: invokevirtual a/Cl.Yg ()F
      // 038: aload 5
      // 03a: ldc2_w 3334685976286038422
      // 03d: lload 3
      // 03e: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: fcmpl
      // 044: ifne 10c
      // 047: goto 054
      // 04a: ldc2_w 3334101867911603196
      // 04d: lload 3
      // 04e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 2
      // 055: invokevirtual a/Cl.Yt ()F
      // 058: aload 5
      // 05a: ldc2_w 3334736793181884554
      // 05d: lload 3
      // 05e: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: fcmpl
      // 064: ifne 10c
      // 067: goto 074
      // 06a: ldc2_w 3334101867911603196
      // 06d: lload 3
      // 06e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 2
      // 075: invokevirtual a/Cl.Yc ()F
      // 078: aload 5
      // 07a: ldc2_w 3333956987679614634
      // 07d: lload 3
      // 07e: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: fcmpl
      // 084: ifne 10c
      // 087: goto 094
      // 08a: ldc2_w 3334101867911603196
      // 08d: lload 3
      // 08e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 2
      // 095: invokevirtual a/Cl.Ye ()F
      // 098: aload 5
      // 09a: ldc2_w 3339470479012358782
      // 09d: lload 3
      // 09e: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: fcmpl
      // 0a4: ifne 10c
      // 0a7: goto 0b4
      // 0aa: ldc2_w 3334101867911603196
      // 0ad: lload 3
      // 0ae: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 2
      // 0b5: invokevirtual a/Cl.Yq ()F
      // 0b8: aload 5
      // 0ba: ldc2_w 3333836799355715820
      // 0bd: lload 3
      // 0be: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: fcmpl
      // 0c4: ifne 10c
      // 0c7: goto 0d4
      // 0ca: ldc2_w 3334101867911603196
      // 0cd: lload 3
      // 0ce: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 2
      // 0d5: invokevirtual a/Cl.eh ()La/od;
      // 0d8: ldc2_w 3334586569644894147
      // 0db: lload 3
      // 0dc: invokedynamic w (Ljava/lang/Object;JJ)I bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: getfield a/t3.X La/Ln;
      // 0e5: ldc2_w 3332752962328309646
      // 0e8: lload 3
      // 0e9: invokedynamic w (Ljava/lang/Object;JJ)I bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: if_icmpne 10c
      // 0f1: goto 0fe
      // 0f4: ldc2_w 3334101867911603196
      // 0f7: lload 3
      // 0f8: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: goto 10d
      // 102: ldc2_w 3334101867911603196
      // 105: lload 3
      // 106: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: bipush 0
      // 10d: ireturn
      // try (22 -> 38): 39 a/Pl
      // try (30 -> 51): 52 a/Pl
      // try (43 -> 64): 65 a/Pl
      // try (56 -> 77): 78 a/Pl
      // try (69 -> 90): 91 a/Pl
      // try (82 -> 106): 107 a/Pl
      // try (95 -> 113): 113 a/Pl
   }

   static {
      long var11 = a ^ 111233366077950L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "§Ké]\u0003T\f PMÚ|¡ïs\u0003";
      int var6 = "§Ké]\u0003T\f PMÚ|¡ïs\u0003".length();
      byte var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte[] var10 = var1.doFinal(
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      f = a<"ÿ">(var0[1], a<"N">(4981412684627739367L, var11), 4982260261705085915L, var11);
      D = a<"ÿ">(var0[0], a<"N">(4981412684627739367L, var11), 4982260261705085915L, var11);
      v = a<"ÿ">(var0[0], a<"N">(4981810893656110461L, var11), 4982260261705085915L, var11);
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

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 27;
         case 2 -> 24;
         case 3 -> 34;
         case 4 -> 58;
         case 5 -> 16;
         case 6 -> 4;
         case 7 -> 46;
         case 8 -> 12;
         case 9 -> 14;
         case 10 -> 63;
         case 11 -> 43;
         case 12 -> 22;
         case 13 -> 25;
         case 14 -> 28;
         case 15 -> 18;
         case 16 -> 3;
         case 17 -> 6;
         case 18 -> 62;
         case 19 -> 54;
         case 20 -> 26;
         case 21 -> 13;
         case 22 -> 56;
         case 23 -> 11;
         case 24 -> 38;
         case 25 -> 44;
         case 26 -> 37;
         case 27 -> 33;
         case 28 -> 51;
         case 29 -> 7;
         case 30 -> 61;
         case 31 -> 15;
         case 32 -> 19;
         case 33 -> 29;
         case 34 -> 47;
         case 35 -> 50;
         case 36 -> 0;
         case 37 -> 59;
         case 38 -> 55;
         case 39 -> 60;
         case 40 -> 48;
         case 41 -> 49;
         case 42 -> 1;
         case 43 -> 10;
         case 44 -> 42;
         case 45 -> 40;
         case 46 -> 35;
         case 47 -> 39;
         case 48 -> 5;
         case 49 -> 53;
         case 50 -> 8;
         case 51 -> 57;
         case 52 -> 32;
         case 53 -> 23;
         case 54 -> 30;
         case 55 -> 45;
         case 56 -> 41;
         case 57 -> 52;
         case 58 -> 36;
         case 59 -> 17;
         case 60 -> 31;
         case 61 -> 20;
         case 62 -> 21;
         default -> 9;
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
      b[0] = "\r>5y";
      b[1] = "UqeJ";
      b[2] = "rT\u000f0";
      b[3] = ".U\u001du";
      b[4] = "K?0\u001f";
      b[5] = float.class;
      d[5] = "java/lang/Float";
      b[6] = ";vjj";
      b[7] = "dBpu";
      b[8] = ":\"p\u000b~";
      b[9] = "NK_S";
      b[10] = int.class;
      d[10] = "java/lang/Integer";
      b[11] = "0\u007fd)";
      b[12] = "c\u0017A=";
      b[13] = "\u0003Q;[8";
      b[14] = "\u0012s\u001cN";
      b[15] = "s*7 ";
      b[16] = "v<]{";
      b[17] = "\u0006`\u0007\u0010";
      b[18] = "W<6%";
      b[19] = long.class;
      d[19] = "java/lang/Long";
      b[20] = "ZK\u0012!^O/k\u0019.O\u0000Ne\u0012%KZ:";
      b[21] = boolean.class;
      d[21] = "java/lang/Boolean";
      b[22] = "\u000bO~";
      b[23] = void.class;
      d[23] = "java/lang/Void";
      b[24] = "0\u0006Y$";
      b[25] = "^\n\u001eS>K+*\u0015\\/\u0004J$\u001eW+^>";
      b[26] = "^\u0019&qa\u0003+9-~pLJ7&ut\u0016>";
      b[27] = "O\u0018\u001c\u0000)hD\u0017\rOHfO\u001c\t\u0015";
      b[28] = "LS9(\"\u0002_E'\u0012\u0002eLS9(\"\u0002_E'";
      b[29] = "\u00070t\u001dW\u0018]5(\u00031[>fq\u0012_[\u0005;\"\u0007\u000f)";
      b[30] = "4\n}O\u0010\u0016'\u001ccu;q4\n}O\u0010\u0016'\u001cc";
      b[31] = "\u001d\t&\u000e[?]]'Bc\u0011,\n~\u0012\r<\u0017W-\u0007]N";
      b[32] = "m\\M\u0007<*&MZ_\u0004V\\E\u0018\u000bn/\"X[_x\u00142\u0018Y\fd/%XXY\u0004";
      b[33] = "pP\u001a\u0013\u0015t,JA\ru1O\b\u001cBIr-SSFEH";
      b[34] = "A8\n%\bS\u000ez\r'zc|:\u0012z\u000b\u0011\u0006g\u0007:\u001e!";
      b[35] = "|bO\u0006E]dv\\D?T\u0016l\u001b\u0003RO|;E\u0015\u0006";
      b[36] = "\r\u000b9n2^Q\u0011bpR\u001d2S??nXP\bp;bb\\\u000f=s3\bN\u0006a9R\r\u000f\nf?)\\M]>\u0001";
      b[37] = "\u000b hW#&\n oTXu5%qF4kT\u007fiC;\u0019";
      b[38] = "\u0018U\nd\b\u0000\u0019U\rgst&TWw\u001dM\u001d\t\u0004bM?";
      b[39] = "\u0010\n);z\"J\u000fu%\u001cs)\\,4ra\u0012\u0001\u007f!\"\u0013";
      b[40] = "\u001f@f\f%\u001aEE:\u0012CT&\u0011b\u0006!YT^ \u0001#+";
      b[41] = "ase8\b-jss3d/[*hb\u0015d!w}\"\u0000T5r%-\u0005>'{ygd;fw~a\u001fj$ &_";
      b[42] = "-F9*O/&Q&>~#BL2&\u0006!s\u0011om\u001cL-\u001d90@7|_nh~";
      b[43] = "\u0014P]w.\bT\u0004\\;\u00164%S\u0005kx\u000b\u001e\u000eV~(yK\n\u0001uw\u0013Y\u0003]?\u0016\u0016\u0018\u000fZ9mGZX\u0002\u0007";
      b[44] = "0\u0005x-]\u00019Qh0&^\u0000Xo4EF<Q;$X";
      b[45] = "6`nC\u0002\u000fv4o\u000f:\u001c\u0007b6Z\u0003\u001db8~\u000b_~=ab]HE`2w\r:Be%u\\T\u000eldu3\u000bGg)6BK\u0013fe\u000e";
      b[46] = "\u0001X#f*e\u0019L0$P~kVwc=w\u0001\u0001)ui";
      b[47] = "/\u0006r\u00164\fu\u001ew\u0019F$\u0011E\"DzWs\u001em@vm/\u0006r\u00164\fu\u001ew\u0019F";
      b[48] = "\u0014([A8%\u0015(\\BC`*(O\u00032*PuZC'\u001a";
      b[49] = "u\"pV\rB~\"f]agO{4XXX*!|\t\u0004;t11@QA)$qUaR706V\u0006A!.\f\r\u0003G4/bA\n\u00064@6S\u001d\\#9=S\u000bWO";
      b[50] = "\n@nY,\u0007\u000b@iZWT4@z\u001b&\bN\u001do[38";
      b[51] = "\u0017Ih\\Sr\\X\u007f\u0004k\u0013&P=P\u0001wXM~\u0004\u0017LH\r|W\u000bw_M}\u0002k";
      b[52] = "L<`>I$\u0007-wfqs}-k!H\"\u000f94g\n\u001a\u0014&sbIh\u0000y5 q";
      b[53] = "\u0019\u0015Jc5wC\u0010\u0016}S\u0001 COl=4\u001b\u001e\u001cymF";
      b[54] = "aAb#4F`Ae O?_Ava>I%\u001cc!+y";
      b[55] = "\u0004J\u0005e\u0017y^OY{q\u0010=\u001c\u0000j\u001f:\u0006AS\u007fOH";
      b[56] = "Z\to$\u0018 \u0015Kh&j4g\u000bw{\u001bb\u001dVb;\u000eR";
      b[57] = "J2_\u0005bQ\u00107\u0003\u001b\u0004/s`Y\u0003{\u001bLaY\u0004x`";
      b[58] = "\"j6sCR\u007f98u>kN<6bF_\u007fak)\\2%o ~WXr16*>^t=;n^\u0003'3=\u0013";
      b[59] = "[4/.to\u0001,*!\u0006kew\u007f|:4\u0007,0x6\u000e";
      b[60] = "Edly@uDdkz;\u001a{dx;Jz\u00019m{_J";
      b[61] = ">\"\n9L3?\"\r:7T\u0000\"\u001e{F<z\u007f\u000b;S\f";
      b[62] = "7;\rPT'm>QN2I\u000em\b_\\d50[J\f\u0016";
      b[63] = "y2/\u00172g%(t\tR\u0014Fn/\u0011k8#4g@7[yk)Dh9\"$-HRg$)l\u0017<+-hlxm<~:wD1&%$\u0017";
      b[64] = "\u0014VW\u0002\u001f-\u0015VP\u0001d`*VC@\u0015\"P\u000bV\u0000\u0000\u0012";
      b[65] = "B_}S{o\u0018\u0017,\u000f\u0018ky\b)\f\u007f4\u0002Yk['\n";
      b[66] = ":\u000f&7\u0006Fq\u001e1o>\u0017\u000b\u0016s;TCu\u000b0oBxeK2<^Cr\u000b3i>";
      b[67] = ">\u007f/NN<5\u007f9E\"\t\u0004&\"\u0014Su~{7TFE";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, t3.class.getClassLoader());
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
            var12 = b(1950192974466069L, 0L);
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1950192974466069L, 0L);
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
            var23 = b(1950192974466069L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'a' && var8 != 'N' && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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
         throw new RuntimeException("a/t3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
