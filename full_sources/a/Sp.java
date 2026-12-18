package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class Sp extends Ss {
   private String Y;
   private @Nullable CN2 W;
   final qg this$0;
   private static final long a = odd.bM(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[24];
   private static final String[] d = new String[24];

   private Sp(qg var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.Y = "";
   }

   @Override
   protected boolean F(_F param1, ME param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sp.a J
      // 03: ldc2_w 452439174800
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8357339541228108909
      // 0b: lload 3
      // 0c: invokedynamic à (JJ)[I bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Sp.this$0 La/qg;
      // 15: ldc2_w 8357185093407288693
      // 18: lload 3
      // 19: invokedynamic Â (Ljava/lang/Object;JJ)La/MY; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: ldc2_w 8357710655521459594
      // 21: lload 3
      // 22: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: astore 6
      // 29: astore 5
      // 2b: aload 0
      // 2c: aload 5
      // 2e: ifnull 98
      // 31: getfield a/Sp.Y Ljava/lang/String;
      // 34: aload 6
      // 36: invokevirtual java/lang/String.contentEquals (Ljava/lang/CharSequence;)Z
      // 39: ifne 97
      // 3c: goto 49
      // 3f: ldc2_w 8357498712701316111
      // 42: lload 3
      // 43: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: aload 6
      // 4c: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // 51: putfield a/Sp.Y Ljava/lang/String;
      // 54: aload 0
      // 55: getfield a/Sp.Y Ljava/lang/String;
      // 58: ldc2_w 8357092724319002874
      // 5b: lload 3
      // 5c: invokedynamic à (Ljava/lang/Object;JJ)La/D7; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: astore 7
      // 63: aload 0
      // 64: aload 7
      // 66: aload 5
      // 68: ifnull 8b
      // 6b: ifnonnull 89
      // 6e: goto 7b
      // 71: ldc2_w 8357498712701316111
      // 74: lload 3
      // 75: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aconst_null
      // 7c: goto 94
      // 7f: ldc2_w 8357498712701316111
      // 82: lload 3
      // 83: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 7
      // 8b: ldc2_w 8357046693561973670
      // 8e: lload 3
      // 8f: invokedynamic à (Ljava/lang/Object;JJ)La/CN2; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: putfield a/Sp.W La/CN2;
      // 97: aload 0
      // 98: getfield a/Sp.W La/CN2;
      // 9b: ifnull e4
      // 9e: ldc2_w 8357354310821461821
      // a1: lload 3
      // a2: invokedynamic à (JJ)La/ia; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: ldc2_w 8357232990743848916
      // aa: lload 3
      // ab: invokedynamic Ã (Ljava/lang/Object;JJ)La/Lb; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: aload 0
      // b1: getfield a/Sp.W La/CN2;
      // b4: aload 2
      // b5: ldc2_w 8357443055012281811
      // b8: lload 3
      // b9: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: aload 5
      // c0: ifnull e1
      // c3: goto d0
      // c6: ldc2_w 8357498712701316111
      // c9: lload 3
      // ca: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: athrow
      // d0: ifeq e4
      // d3: goto e0
      // d6: ldc2_w 8357498712701316111
      // d9: lload 3
      // da: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: athrow
      // e0: bipush 1
      // e1: goto e5
      // e4: bipush 0
      // e5: ireturn
      // try (17 -> 24): 25 a/Pl
      // try (39 -> 44): 45 a/Pl
      // try (43 -> 51): 51 a/Pl
      // try (61 -> 77): 78 a/Pl
      // try (63 -> 83): 84 a/Pl
   }

   @Override
   public String toString() {
      long var1 = a ^ 84257631866881L;
      return b + this.Y;
   }

   static {
      b();
      long var0 = a ^ 544329322639L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(" %pT\u008déP\u0093".getBytes("ISO-8859-1"));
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

   private static int e(long var0, long var2) {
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
         case 0 -> 52;
         case 1 -> 24;
         case 2 -> 20;
         case 3 -> 17;
         case 4 -> 6;
         case 5 -> 3;
         case 6 -> 47;
         case 7 -> 40;
         case 8 -> 57;
         case 9 -> 51;
         case 10 -> 62;
         case 11 -> 7;
         case 12 -> 15;
         case 13 -> 1;
         case 14 -> 30;
         case 15 -> 27;
         case 16 -> 59;
         case 17 -> 55;
         case 18 -> 39;
         case 19 -> 61;
         case 20 -> 11;
         case 21 -> 56;
         case 22 -> 10;
         case 23 -> 54;
         case 24 -> 2;
         case 25 -> 29;
         case 26 -> 53;
         case 27 -> 26;
         case 28 -> 63;
         case 29 -> 9;
         case 30 -> 38;
         case 31 -> 58;
         case 32 -> 13;
         case 33 -> 49;
         case 34 -> 19;
         case 35 -> 50;
         case 36 -> 31;
         case 37 -> 32;
         case 38 -> 46;
         case 39 -> 33;
         case 40 -> 14;
         case 41 -> 34;
         case 42 -> 22;
         case 43 -> 37;
         case 44 -> 42;
         case 45 -> 44;
         case 46 -> 0;
         case 47 -> 8;
         case 48 -> 18;
         case 49 -> 25;
         case 50 -> 5;
         case 51 -> 41;
         case 52 -> 45;
         case 53 -> 4;
         case 54 -> 16;
         case 55 -> 12;
         case 56 -> 48;
         case 57 -> 36;
         case 58 -> 43;
         case 59 -> 21;
         case 60 -> 35;
         case 61 -> 23;
         case 62 -> 60;
         default -> 28;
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

   private static void b() {
      c[0] = "\f\u0003[Z";
      c[1] = "LJzs";
      c[2] = "\u0004\u000f";
      c[3] = "$+\u001fV";
      c[4] = "3<T\u000b";
      c[5] = "\u0001{'vx#\nt69\u0015'\nh\u0002r':\u000et2r";
      c[6] = "U\u001dO}";
      c[7] = "\u0011*/b";
      c[8] = "upDX!";
      c[9] = "\u0003)Eb";
      c[10] = boolean.class;
      d[10] = "java/lang/Boolean";
      c[11] = "\u000b2g\u0014";
      c[12] = "\u0012\\:0o?\u0019S+\u007f\u0012'\nT\"6";
      c[13] = "g}>z";
      c[14] = "nN\u0007r\u0015\u000feA\u0016=t\u0001nJ\u0012g";
      c[15] = "maO_25'0\u0012I[\tVe\u0011Xj{;#[RbD";
      c[16] = "7Ru\"n\u001e|Re[K&7Ru\"n\u001e|Re[";
      c[17] = "\u00041nu\u0000\"\u000f, \u001f\u001fPL28e\u00061O-,xm";
      c[18] = "I+1ByV\u0017dcX\u0005_u'#D|D\u0019r7\u001c{6If;XwZ\u001crc_\u0005";
      c[19] = "Q\"\u001f\u001deyZ7\u0019\u001f\u0004tku\u001d\u0010iy\u0011#\u0007\u0010\u007f\u0014U'DE?t\u0002y\u0018\u0011\u0004+\u0004(\u0014\u0014fiV1N~";
      c[20] = "/Pi\u000f\u0001 s\u0007k\u0001\u007f;\u0010\u0006a\u0005\r5hVu\\\u0007^/Pi\u000f\u0001 s\u0007k\u0001\u007f";
      c[21] = "t#mk4h\"9m}Y_I\u007fet0l7#2v>\u0012t#mk4h\"9m}Y";
      c[22] = "\u0017hTC\u0011M\\hD:1u\u0016>JY\u0013\u0018\u001d+L[r";
      c[23] = "\u0016\u0016w%YCI\u001de! 2~}1pD\u0000N\f{!\u0019\u0016";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Sp.class.getClassLoader());
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(1039543472976525L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1039543472976525L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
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
            var23 = f(1039543472976525L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 'f' && var8 != 'h' && var8 != 237) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Sp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
