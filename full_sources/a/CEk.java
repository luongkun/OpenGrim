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

public class CEk {
   private final String f;
   private final boolean d;
   private oy H;
   private oy N;
   private static final long a = odd.jv(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[22];
   private static final String[] e = new String[22];

   CEk(String var1, boolean var2) {
      this.f = var1;
      this.d = var2;
   }

   oy L(Object[] var1) {
      return this.H;
   }

   oy Q(Object[] var1) {
      return this.N;
   }

   boolean M(Object[] param1) {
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
      // 0c: getstatic a/CEk.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5284942269873352433
      // 15: lload 2
      // 16: invokedynamic k (JJ)Ljava/lang/String; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 6a
      // 23: getfield a/CEk.H La/oy;
      // 26: ifnull 69
      // 29: goto 36
      // 2c: ldc2_w -5284877993563141975
      // 2f: lload 2
      // 30: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/CEk.H La/oy;
      // 3a: bipush 0
      // 3b: anewarray 4
      // 3e: ldc2_w -5282726619906437240
      // 41: lload 2
      // 42: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 4
      // 49: ifnonnull b6
      // 4c: goto 59
      // 4f: ldc2_w -5284877993563141975
      // 52: lload 2
      // 53: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: ifne b5
      // 5c: goto 69
      // 5f: ldc2_w -5284877993563141975
      // 62: lload 2
      // 63: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: aload 4
      // 6c: ifnonnull 90
      // 6f: getfield a/CEk.N La/oy;
      // 72: ifnull b9
      // 75: goto 82
      // 78: ldc2_w -5284877993563141975
      // 7b: lload 2
      // 7c: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: goto 90
      // 86: ldc2_w -5284877993563141975
      // 89: lload 2
      // 8a: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: getfield a/CEk.N La/oy;
      // 93: bipush 0
      // 94: anewarray 4
      // 97: ldc2_w -5282726619906437240
      // 9a: lload 2
      // 9b: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: aload 4
      // a2: ifnonnull b6
      // a5: ifeq b9
      // a8: goto b5
      // ab: ldc2_w -5284877993563141975
      // ae: lload 2
      // af: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: bipush 1
      // b6: goto ba
      // b9: bipush 0
      // ba: ireturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 35): 36 a/Pl
      // try (26 -> 41): 42 a/Pl
      // try (47 -> 51): 52 a/Pl
      // try (49 -> 57): 58 a/Pl
      // try (62 -> 71): 72 a/Pl
   }

   void J(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 34197059866738L;
      this.H = a<"y">(this, new Object[]{this.H, this.f, var4}, -2010062630200206729L, var2);
      this.N = a<"y">(this, new Object[]{this.N, this.f + b, var4}, -2010062630200206729L, var2);
   }

   void b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 18161064381041L;
      oy var10002 = this.H;
      a<"y">(this, new Object[]{var4, var10002}, -9104199423958835251L, var2);
      var10002 = this.N;
      a<"y">(this, new Object[]{var4, var10002}, -9104199423958835251L, var2);
   }

   void w(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 62732222965884L;
      a<"y">(this, new Object[]{this.H, var4}, 9086207313286256257L, var2);
      a<"y">(this, new Object[]{this.N, var4}, 9086207313286256257L, var2);
      this.H = null;
      this.N = null;
   }

   private oy h(Object[] param1) {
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
      // 04: checkcast a/oy
      // 07: astore 5
      // 09: dup
      // 0a: bipush 2
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 3
      // 13: pop
      // 14: getstatic a/CEk.a J
      // 17: lload 3
      // 18: lxor
      // 19: lstore 3
      // 1a: lload 3
      // 1b: dup2
      // 1c: ldc2_w 37031150776946
      // 1f: lxor
      // 20: lstore 6
      // 22: dup2
      // 23: ldc2_w 49029588230482
      // 26: lxor
      // 27: lstore 8
      // 29: pop2
      // 2a: ldc2_w 715533771803733577
      // 2d: lload 3
      // 2e: invokedynamic k (JJ)Ljava/lang/String; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: astore 10
      // 35: aload 5
      // 37: aload 10
      // 39: ifnonnull 86
      // 3c: ifnonnull 6a
      // 3f: goto 4c
      // 42: ldc2_w 715610933028419567
      // 45: lload 3
      // 46: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: new a/oy
      // 4f: dup
      // 50: lload 8
      // 52: aload 1
      // 53: bipush 1
      // 54: aaload
      // 55: checkcast java/lang/String
      // 58: aload 0
      // 59: getfield a/CEk.d Z
      // 5c: invokespecial a/oy.<init> (JLjava/lang/String;Z)V
      // 5f: areturn
      // 60: ldc2_w 715610933028419567
      // 63: lload 3
      // 64: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 5
      // 6c: lload 6
      // 6e: bipush 1
      // 6f: anewarray 4
      // 72: dup_x2
      // 73: dup_x2
      // 74: pop
      // 75: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78: bipush 0
      // 79: swap
      // 7a: aastore
      // 7b: ldc2_w 715816353840355375
      // 7e: lload 3
      // 7f: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 5
      // 86: areturn
      // try (31 -> 35): 36 a/Pl
      // try (34 -> 51): 51 a/Pl
   }

   private void N(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/oy
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/CEk.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 111913953695754
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w -697672411116023306
      // 26: lload 2
      // 27: invokedynamic k (JJ)Ljava/lang/String; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 7
      // 2e: aload 4
      // 30: aload 7
      // 32: ifnonnull 47
      // 35: ifnull 90
      // 38: goto 45
      // 3b: ldc2_w -697753558103783344
      // 3e: lload 2
      // 3f: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 4
      // 47: aload 7
      // 49: ifnonnull 78
      // 4c: bipush 0
      // 4d: anewarray 4
      // 50: ldc2_w -696158527266467983
      // 53: lload 2
      // 54: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ifeq 90
      // 5c: goto 69
      // 5f: ldc2_w -697753558103783344
      // 62: lload 2
      // 63: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 4
      // 6b: goto 78
      // 6e: ldc2_w -697753558103783344
      // 71: lload 2
      // 72: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: lload 5
      // 7a: bipush 1
      // 7b: anewarray 4
      // 7e: dup_x2
      // 7f: dup_x2
      // 80: pop
      // 81: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 84: bipush 0
      // 85: swap
      // 86: aastore
      // 87: ldc2_w -697571866142519960
      // 8a: lload 2
      // 8b: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CEk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: return
      // try (27 -> 31): 32 a/Pl
      // try (37 -> 45): 46 a/Pl
      // try (39 -> 51): 52 a/Pl
   }

   private void T(Object[] var1) {
      oy var2 = (oy)var1[0];
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      String var5 = a<"k">(3163041360757591106L, var3);

      oy var10000;
      label22: {
         try {
            var10000 = var2;
            if (var5 != null) {
               break label22;
            }

            if (var2 == null) {
               return;
            }
         } catch (Pl var6) {
            throw a<"k">(var6, 3162981787390465508L, var3);
         }

         var10000 = var2;
      }

      var10000.destroyBuffers();
   }

   static {
      a();
      long var0 = a ^ 112999569700428L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("úï\u001cëÚ-,R¨Yã}Ãe\u001a$".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 16;
         case 2 -> 8;
         case 3 -> 6;
         case 4 -> 54;
         case 5 -> 40;
         case 6 -> 22;
         case 7 -> 28;
         case 8 -> 44;
         case 9 -> 43;
         case 10 -> 35;
         case 11 -> 51;
         case 12 -> 48;
         case 13 -> 56;
         case 14 -> 1;
         case 15 -> 15;
         case 16 -> 17;
         case 17 -> 55;
         case 18 -> 59;
         case 19 -> 37;
         case 20 -> 20;
         case 21 -> 2;
         case 22 -> 5;
         case 23 -> 32;
         case 24 -> 12;
         case 25 -> 58;
         case 26 -> 19;
         case 27 -> 63;
         case 28 -> 14;
         case 29 -> 49;
         case 30 -> 38;
         case 31 -> 25;
         case 32 -> 62;
         case 33 -> 29;
         case 34 -> 61;
         case 35 -> 21;
         case 36 -> 53;
         case 37 -> 33;
         case 38 -> 52;
         case 39 -> 36;
         case 40 -> 9;
         case 41 -> 42;
         case 42 -> 3;
         case 43 -> 41;
         case 44 -> 4;
         case 45 -> 57;
         case 46 -> 13;
         case 47 -> 47;
         case 48 -> 31;
         case 49 -> 34;
         case 50 -> 10;
         case 51 -> 27;
         case 52 -> 26;
         case 53 -> 30;
         case 54 -> 7;
         case 55 -> 60;
         case 56 -> 45;
         case 57 -> 39;
         case 58 -> 23;
         case 59 -> 18;
         case 60 -> 46;
         case 61 -> 0;
         case 62 -> 50;
         default -> 11;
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
      c[0] = "|K\u0004A";
      c[1] = "h-\u0000i3\rc\"\u0011&N\u0015p%\u0018o";
      c[2] = "9%+O\u001e";
      c[3] = "E\u0019&C";
      c[4] = "zNh_";
      c[5] = "\n\u001eX{\u0003%\u007f>St\u0012j\u001e0X\u007f\u00160j";
      c[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      c[7] = ",U\b#'>Yu\u0003,6q8{\b'2+L";
      c[8] = void.class;
      e[8] = "java/lang/Void";
      c[9] = "\u0004A\u0019]+jqa\u0012R:%\u0010o\u0019Y>\u007fd";
      c[10] = "L\u0014h;3L94c4\"\u0003X:h?&Y,";
      c[11] = "ZI5\b(\u000b/i>\u00079DNg5\f=\u001e:";
      c[12] = "x\u001e\u0007/S\u001b\r>\f BTl0\u0007+F\u000e\u0018";
      c[13] = "\u00113\u0013\u0001\u000bP\u001a<\u0002Nj^\u00117\u0006\u0014";
      c[14] = "({<oSAv#y5/$\u0011)1:U\u0011pr<4Kx,k{;L\u001bq'{4/";
      c[15] = "{D\u0012R\u0004z#\u001f\u0015QoR@O\fQ\u0015x!\u0014\u0001_\u000b\u0011|\u0014\u0004[\u000e~?\u0004\u0007]o";
      c[16] = "?\u001d-MGroH.0}\u000f)N/R\u0003c)\rw0";
      c[17] = "\u0006\u0011D`\u000e2XI\u0001:rb?I^=\u0015tC\u000fE8J\u000b\u0005\u0016Y8\rwC\r\\gr";
      c[18] = "B\u0015NI/y\u001cM\u000b\u0013S {GC\u001c))\u001a\u001cN\u00127@@L]\u001f8+\u0018\u0017Z\u001cS";
      c[19] = "\u001cqN\u000b'hD*I\bLI'zP\b6jF!]\u0006(\u0003\u001a8\u001a\t/`Gt\u001a\u0006L";
      c[20] = "\b.ivdJPunu\u000fG3%wuuHR~z{k!\u000eg=tlBS+={\u000f";
      c[21] = "^\u0007%eDR\u0000_`?8-gU(0B\u0002\u0006\u000e%>\\kZ\u0017b1[\b\u0007[b>8";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, CEk.class.getClassLoader());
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
            var12 = b(915232815602509L, 0L);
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(915232815602509L, 0L);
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
            var23 = b(915232815602509L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 227 && var8 != 186 && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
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
         throw new RuntimeException("a/CEk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
