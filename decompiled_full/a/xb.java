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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class xb extends xK {
   private static final long b = odd.ve(MethodHandles.lookup().lookupClass());
   private static final String[] k;
   private static final ConcurrentMap o;
   private static final Map p = new HashMap(13);
   private static final Object[] s = new Object[15];
   private static final String[] t = new String[15];

   public xb() {
      long var1 = b ^ 78755099768208L;
      super(a<"e">(25068, 5782729966749774288L ^ var1), a<"e">(1251, 5640515713312232668L ^ var1));
      d<"¢">(this, mJ.y, 2317958815139488931L, var1);
   }

   @Override
   protected @Nullable String N(SI param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xb.b J
      // 003: ldc2_w 87660071247705
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -8438743877767553964
      // 00b: lload 3
      // 00c: invokedynamic K (JJ)Ljava/lang/String; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: iload 2
      // 014: aload 5
      // 016: ifnonnull 057
      // 019: ifeq 041
      // 01c: goto 029
      // 01f: ldc2_w -8438663151864074565
      // 022: lload 3
      // 023: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: sipush 22036
      // 02c: ldc2_w 2194682696486350048
      // 02f: lload 3
      // 030: lxor
      // 031: invokedynamic e (IJ)Ljava/lang/String; bsm=a/xb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: areturn
      // 037: ldc2_w -8438663151864074565
      // 03a: lload 3
      // 03b: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: aload 1
      // 042: aload 5
      // 044: ifnonnull 05b
      // 047: instanceof a/zr
      // 04a: goto 057
      // 04d: ldc2_w -8438663151864074565
      // 050: lload 3
      // 051: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: ifeq 065
      // 05a: aload 1
      // 05b: checkcast a/zr
      // 05e: astore 6
      // 060: aload 5
      // 062: ifnull 071
      // 065: aconst_null
      // 066: areturn
      // 067: ldc2_w -8438663151864074565
      // 06a: lload 3
      // 06b: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 6
      // 073: aload 5
      // 075: ifnonnull 0b4
      // 078: ldc2_w -8438973520266843785
      // 07b: lload 3
      // 07c: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ifeq 0a5
      // 084: goto 091
      // 087: ldc2_w -8438663151864074565
      // 08a: lload 3
      // 08b: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: sipush 22036
      // 094: ldc2_w 2194682696486350048
      // 097: lload 3
      // 098: lxor
      // 099: invokedynamic e (IJ)Ljava/lang/String; bsm=a/xb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: astore 7
      // 0a0: aload 5
      // 0a2: ifnull 124
      // 0a5: aload 6
      // 0a7: goto 0b4
      // 0aa: ldc2_w -8438663151864074565
      // 0ad: lload 3
      // 0ae: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 5
      // 0b6: ifnonnull 0f5
      // 0b9: ldc2_w -8439108240652409173
      // 0bc: lload 3
      // 0bd: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ifeq 0e6
      // 0c5: goto 0d2
      // 0c8: ldc2_w -8438663151864074565
      // 0cb: lload 3
      // 0cc: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: sipush 30412
      // 0d5: ldc2_w 6860639877686348860
      // 0d8: lload 3
      // 0d9: lxor
      // 0da: invokedynamic e (IJ)Ljava/lang/String; bsm=a/xb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: astore 7
      // 0e1: aload 5
      // 0e3: ifnull 124
      // 0e6: aload 6
      // 0e8: goto 0f5
      // 0eb: ldc2_w -8438663151864074565
      // 0ee: lload 3
      // 0ef: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: ldc2_w -8438818514457445597
      // 0f8: lload 3
      // 0f9: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/xb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ifeq 115
      // 101: sipush 7420
      // 104: ldc2_w 3581049069309928971
      // 107: lload 3
      // 108: lxor
      // 109: invokedynamic e (IJ)Ljava/lang/String; bsm=a/xb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: astore 7
      // 110: aload 5
      // 112: ifnull 124
      // 115: sipush 19987
      // 118: ldc2_w 372499479160681698
      // 11b: lload 3
      // 11c: lxor
      // 11d: invokedynamic e (IJ)Ljava/lang/String; bsm=a/xb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: astore 7
      // 124: aload 7
      // 126: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 23): 23 a/Pl
      // try (27 -> 31): 32 a/Pl
      // try (40 -> 44): 44 a/Pl
      // try (48 -> 55): 56 a/Pl
      // try (66 -> 69): 70 a/Pl
      // try (74 -> 80): 81 a/Pl
      // try (91 -> 94): 95 a/Pl
   }

   static {
      a();
      long var0 = b ^ 106128351182009L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "ªEº\u009biOQ~òßº»³ïKï \u0089³hA÷Ï°\u008cìs¦îÉ®\u0018ò#\u00ad´\u000b\u0007@Üü´¹\u0089Á\u001b\u0002\u008f\u001d\u0018\u009f+\u001aøäðñ£\u0003\u0095O{dEÓg?}Ð\u001c\u001fx\u001e\u0099 ¹Lzã<êRÉ\\XÂ\u0091¯Æ\u0081_¾ò\u0082\n1Æ8£ÃV[¨\u009bQ\u0095-";
      int var8 = "ªEº\u009biOQ~òßº»³ïKï \u0089³hA÷Ï°\u008cìs¦îÉ®\u0018ò#\u00ad´\u000b\u0007@Üü´¹\u0089Á\u001b\u0002\u008f\u001d\u0018\u009f+\u001aøäðñ£\u0003\u0095O{dEÓg?}Ð\u001c\u001fx\u001e\u0099 ¹Lzã<êRÉ\\XÂ\u0091¯Æ\u0081_¾ò\u0082\n1Æ8£ÃV[¨\u009bQ\u0095-"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     k = var9;
                     o = new ConcurrentHashMap();
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u008c¯<:ÿû_8\u008e¼%ÔÙé½xq\u009c«ØæÇÒN æ³ùí\n/ám_\u0093¿\u0083\u0015U£\u0085\u0019=vpW`)v\u001b\u0003\rÈO\u001ek~";
                  var8 = "\u008c¯<:ÿû_8\u008e¼%ÔÙé½xq\u009c«ØæÇÒN æ³ùí\n/ám_\u0093¿\u0083\u0015U£\u0085\u0019=vpW`)v\u001b\u0003\rÈO\u001ek~".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12308;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = o.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])p.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            p.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/xb", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = k[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = o.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/xb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      }

      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 53;
         case 2 -> 45;
         case 3 -> 42;
         case 4 -> 43;
         case 5 -> 49;
         case 6 -> 38;
         case 7 -> 57;
         case 8 -> 14;
         case 9 -> 35;
         case 10 -> 5;
         case 11 -> 36;
         case 12 -> 17;
         case 13 -> 59;
         case 14 -> 46;
         case 15 -> 54;
         case 16 -> 56;
         case 17 -> 6;
         case 18 -> 13;
         case 19 -> 22;
         case 20 -> 3;
         case 21 -> 55;
         case 22 -> 18;
         case 23 -> 30;
         case 24 -> 15;
         case 25 -> 10;
         case 26 -> 9;
         case 27 -> 37;
         case 28 -> 41;
         case 29 -> 60;
         case 30 -> 12;
         case 31 -> 28;
         case 32 -> 40;
         case 33 -> 61;
         case 34 -> 52;
         case 35 -> 4;
         case 36 -> 62;
         case 37 -> 48;
         case 38 -> 26;
         case 39 -> 23;
         case 40 -> 44;
         case 41 -> 8;
         case 42 -> 21;
         case 43 -> 19;
         case 44 -> 34;
         case 45 -> 20;
         case 46 -> 32;
         case 47 -> 63;
         case 48 -> 2;
         case 49 -> 29;
         case 50 -> 47;
         case 51 -> 0;
         case 52 -> 16;
         case 53 -> 25;
         case 54 -> 24;
         case 55 -> 27;
         case 56 -> 7;
         case 57 -> 11;
         case 58 -> 1;
         case 59 -> 31;
         case 60 -> 39;
         case 61 -> 58;
         case 62 -> 51;
         default -> 50;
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

      t[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      s[0] = "N^5\\";
      s[1] = "2\u001f*\f\u0004\u00049\u0010;Cy\u001c*\u00172\n";
      s[2] = "\u0014=0W";
      s[3] = "]Z[\"";
      s[4] = "5\bgx";
      s[5] = boolean.class;
      t[5] = "java/lang/Boolean";
      s[6] = "1)cF";
      s[7] = "<\u001c$<";
      s[8] = "\\\u001b*?\u0006zW\u0014;pgt\\\u001f?*";
      s[9] = "\bP7T\u000e)RYv\u00122O3\u0001*FXpW\u0001%TX\u0011";
      s[10] = "3ZU\u000f)V.UWh^)eWC\u0012}Fc\u0007]\f\u0011";
      s[11] = "&Lx3/ \"\u00112hI2\u001f\u0015n6($vN;h4[%C=h62~\u0016ctI";
      s[12] = "\bgn{5.\f:$ S\u001918$<joK:,&9U\fkq?(6\ftp$S";
      s[13] = "[[\fvx\u000e\u0001RM0D|`\n\u0011d.W\u0004\n\u001ev.6";
      s[14] = ";\u001au,>ia\u00134j\u0002\u0013\u0000Kh>h0dKg,hQ";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4], false, xb.class.getClassLoader());
            s[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            s[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  s[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(618169236184231L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            s[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(618169236184231L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  s[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(618169236184231L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 'p' && var8 != 192 && var8 != 206) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)s[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)s[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/xb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
