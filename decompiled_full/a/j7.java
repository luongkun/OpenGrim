package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.HashMap;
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
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.minecraft.util.Util;

public class j7 implements ia {
   private final eq I;
   private final mx W;
   private final WV M;
   private final Np t;
   private final nf C;
   private final CEv A;
   private final TJ H;
   private final Ky l;
   private final AD K;
   private final El T;
   private final DN R;
   private final jp E;
   private final nQ Y;
   private final Hw U;
   private final ec D;
   private final JE Q;
   private final iA u;
   private final QK y;
   private final vq X;
   private final aa h;
   private final ew z;
   private final CJn w;
   private final CE3 q;
   private final C0e L;
   private final vW g;
   private final VW c;
   private final mE s;
   private final n7 j;
   private final m4 J;
   private static final long b = odd.Mo(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] i = new Object[12];
   private static final String[] k = new String[12];

   public j7() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/j7.b J
      // 003: ldc2_w 85484517798367
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 1295938057888
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: aload 0
      // 011: invokespecial java/lang/Object.<init> ()V
      // 014: aload 0
      // 015: new a/Vt
      // 018: dup
      // 019: invokespecial a/Vt.<init> ()V
      // 01c: putfield a/j7.I La/eq;
      // 01f: aload 0
      // 020: new a/C0W
      // 023: dup
      // 024: invokespecial a/C0W.<init> ()V
      // 027: putfield a/j7.W La/mx;
      // 02a: aload 0
      // 02b: new a/oG
      // 02e: dup
      // 02f: invokespecial a/oG.<init> ()V
      // 032: putfield a/j7.M La/WV;
      // 035: aload 0
      // 036: new a/Hi
      // 039: dup
      // 03a: invokespecial a/Hi.<init> ()V
      // 03d: putfield a/j7.t La/Np;
      // 040: aload 0
      // 041: new a/K6
      // 044: dup
      // 045: invokespecial a/K6.<init> ()V
      // 048: putfield a/j7.C La/nf;
      // 04b: aload 0
      // 04c: new a/CEX
      // 04f: dup
      // 050: invokespecial a/CEX.<init> ()V
      // 053: putfield a/j7.A La/CEv;
      // 056: aload 0
      // 057: new a/KD
      // 05a: dup
      // 05b: invokespecial a/KD.<init> ()V
      // 05e: putfield a/j7.H La/TJ;
      // 061: aload 0
      // 062: new a/vR
      // 065: dup
      // 066: invokespecial a/vR.<init> ()V
      // 069: putfield a/j7.l La/Ky;
      // 06c: aload 0
      // 06d: new a/Cp
      // 070: dup
      // 071: invokespecial a/Cp.<init> ()V
      // 074: putfield a/j7.K La/AD;
      // 077: aload 0
      // 078: new a/C0n
      // 07b: dup
      // 07c: invokespecial a/C0n.<init> ()V
      // 07f: putfield a/j7.T La/El;
      // 082: aload 0
      // 083: new a/mD
      // 086: dup
      // 087: lload 3
      // 088: invokespecial a/mD.<init> (J)V
      // 08b: putfield a/j7.R La/DN;
      // 08e: aload 0
      // 08f: new a/CJv
      // 092: dup
      // 093: invokespecial a/CJv.<init> ()V
      // 096: putfield a/j7.E La/jp;
      // 099: aload 0
      // 09a: new a/CEl
      // 09d: dup
      // 09e: invokespecial a/CEl.<init> ()V
      // 0a1: putfield a/j7.Y La/nQ;
      // 0a4: aload 0
      // 0a5: new a/Tw
      // 0a8: dup
      // 0a9: invokespecial a/Tw.<init> ()V
      // 0ac: putfield a/j7.U La/Hw;
      // 0af: aload 0
      // 0b0: new a/HL
      // 0b3: dup
      // 0b4: invokespecial a/HL.<init> ()V
      // 0b7: putfield a/j7.D La/ec;
      // 0ba: aload 0
      // 0bb: new a/lV
      // 0be: dup
      // 0bf: invokespecial a/lV.<init> ()V
      // 0c2: putfield a/j7.Q La/JE;
      // 0c5: aload 0
      // 0c6: new a/Db
      // 0c9: dup
      // 0ca: invokespecial a/Db.<init> ()V
      // 0cd: putfield a/j7.u La/iA;
      // 0d0: aload 0
      // 0d1: new a/nb
      // 0d4: dup
      // 0d5: invokespecial a/nb.<init> ()V
      // 0d8: putfield a/j7.y La/QK;
      // 0db: aload 0
      // 0dc: new a/CPR
      // 0df: dup
      // 0e0: invokespecial a/CPR.<init> ()V
      // 0e3: putfield a/j7.X La/vq;
      // 0e6: aload 0
      // 0e7: new a/Eg
      // 0ea: dup
      // 0eb: invokespecial a/Eg.<init> ()V
      // 0ee: putfield a/j7.h La/aa;
      // 0f1: ldc2_w 6174063332665110870
      // 0f4: lload 1
      // 0f5: invokedynamic ñ (JJ)I bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 0
      // 0fb: new a/q
      // 0fe: dup
      // 0ff: invokespecial a/q.<init> ()V
      // 102: putfield a/j7.z La/ew;
      // 105: aload 0
      // 106: new a/C0g
      // 109: dup
      // 10a: invokespecial a/C0g.<init> ()V
      // 10d: putfield a/j7.w La/CJn;
      // 110: aload 0
      // 111: new a/JN
      // 114: dup
      // 115: invokespecial a/JN.<init> ()V
      // 118: putfield a/j7.q La/CE3;
      // 11b: aload 0
      // 11c: new a/Rz
      // 11f: dup
      // 120: invokespecial a/Rz.<init> ()V
      // 123: putfield a/j7.L La/C0e;
      // 126: aload 0
      // 127: new a/CuZ
      // 12a: dup
      // 12b: invokespecial a/CuZ.<init> ()V
      // 12e: putfield a/j7.g La/vW;
      // 131: istore 5
      // 133: aload 0
      // 134: new a/S5
      // 137: dup
      // 138: invokespecial a/S5.<init> ()V
      // 13b: putfield a/j7.c La/VW;
      // 13e: aload 0
      // 13f: new a/If
      // 142: dup
      // 143: invokespecial a/If.<init> ()V
      // 146: putfield a/j7.s La/mE;
      // 149: aload 0
      // 14a: new a/EK
      // 14d: dup
      // 14e: invokespecial a/EK.<init> ()V
      // 151: putfield a/j7.j La/n7;
      // 154: aload 0
      // 155: new a/iu
      // 158: dup
      // 159: invokespecial a/iu.<init> ()V
      // 15c: putfield a/j7.J La/m4;
      // 15f: iload 5
      // 161: ifeq 195
      // 164: ldc2_w 6173969272504754547
      // 167: lload 1
      // 168: invokedynamic ñ (JJ)Z bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ifeq 18b
      // 170: goto 17d
      // 173: ldc2_w 6173911525276893657
      // 176: lload 1
      // 177: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: bipush 0
      // 17e: goto 18c
      // 181: ldc2_w 6173911525276893657
      // 184: lload 1
      // 185: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: bipush 1
      // 18c: ldc2_w 6174112126526330201
      // 18f: lload 1
      // 190: invokedynamic ñ (ZJJ)V bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: return
      // try (142 -> 168): 169 a/Pl
      // try (164 -> 175): 175 a/Pl
   }

   @Override
   public void p(String var1) {
      V3.p.keyboardHandler.setClipboard(var1);
   }

   @Override
   public String b() {
      return V3.p.keyboardHandler.getClipboard();
   }

   @Override
   public void L(Path var1) {
      Util.getPlatform().openPath(var1);
   }

   @Override
   public eq g() {
      return this.I;
   }

   @Override
   public mx O() {
      return this.W;
   }

   @Override
   public WV T() {
      return this.M;
   }

   @Override
   public Np A() {
      return this.t;
   }

   @Override
   public nf R() {
      return this.C;
   }

   @Override
   public CEv z() {
      return this.A;
   }

   @Override
   public TJ n() {
      return this.H;
   }

   @Override
   public Ky i() {
      return this.l;
   }

   @Override
   public AD j() {
      return this.K;
   }

   @Override
   public pX K() {
      return La.L;
   }

   @Override
   public El D() {
      return this.T;
   }

   @Override
   public DN J() {
      return this.R;
   }

   @Override
   public vH G() {
      return new k();
   }

   @Override
   public Lb K() {
      return eI.m;
   }

   @Override
   public HD s() {
      return AA.w;
   }

   @Override
   public jp M() {
      return this.E;
   }

   @Override
   public nQ J() {
      return this.Y;
   }

   @Override
   public Hw u() {
      return this.U;
   }

   @Override
   public ec e() {
      return this.D;
   }

   @Override
   public JE z() {
      return this.Q;
   }

   @Override
   public iA U() {
      return this.u;
   }

   @Override
   public QK L() {
      return this.y;
   }

   @Override
   public vq t() {
      return this.X;
   }

   @Override
   public aa q() {
      return this.h;
   }

   @Override
   public ew Y() {
      return this.z;
   }

   @Override
   public CJn l() {
      return this.w;
   }

   @Override
   public CE3 w() {
      return this.q;
   }

   @Override
   public C0e j() {
      return this.L;
   }

   @Override
   public vW J() {
      return this.g;
   }

   @Override
   public VW r() {
      return this.c;
   }

   @Override
   public mE A() {
      return this.s;
   }

   @Override
   public n7 R() {
      return this.j;
   }

   @Override
   public m4 O() {
      return this.J;
   }

   @Override
   public String u() {
      long var1 = b ^ 20767871577788L;
      return ((ModContainer)FabricLoader.getInstance().getModContainer(a<"x">(29842, 2743136511603891341L ^ var1)).orElseThrow())
         .getMetadata()
         .getVersion()
         .getFriendlyString();
   }

   @Override
   public List<String> N() {
      return FabricLoaderImpl.INSTANCE.getAllMods().stream().map(var0 -> var0.getMetadata().getName()).toList();
   }

   @Override
   public String T() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/j7.b J
      // 03: ldc2_w 17836689800242
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6360191411930447035
      // 0b: lload 1
      // 0c: invokedynamic ñ (JJ)I bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: invokestatic com/mojang/blaze3d/systems/RenderSystem.tryGetDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 14: astore 4
      // 16: istore 3
      // 17: aload 4
      // 19: iload 3
      // 1a: ifne 47
      // 1d: ifnonnull 45
      // 20: goto 2d
      // 23: ldc2_w 6360066005754956852
      // 26: lload 1
      // 27: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: sipush 16249
      // 30: ldc2_w 4846169656734483951
      // 33: lload 1
      // 34: lxor
      // 35: invokedynamic x (IJ)Ljava/lang/String; bsm=a/j7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: areturn
      // 3b: ldc2_w 6360066005754956852
      // 3e: lload 1
      // 3f: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 4
      // 47: invokevirtual com/mojang/blaze3d/systems/GpuDevice.getDeviceInfo ()Lcom/mojang/blaze3d/systems/DeviceInfo;
      // 4a: astore 5
      // 4c: aload 5
      // 4e: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.backendName ()Ljava/lang/String;
      // 51: aload 5
      // 53: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.name ()Ljava/lang/String;
      // 56: aload 5
      // 58: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.vendorName ()Ljava/lang/String;
      // 5b: aload 5
      // 5d: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.driverInfo ()Ljava/lang/String;
      // 60: astore 6
      // 62: astore 7
      // 64: astore 8
      // 66: sipush 13866
      // 69: ldc2_w 9018494651653459134
      // 6c: lload 1
      // 6d: lxor
      // 6e: invokedynamic x (IJ)Ljava/lang/String; bsm=a/j7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 8
      // 75: sipush 21090
      // 78: ldc2_w 5126411716954450167
      // 7b: lload 1
      // 7c: lxor
      // 7d: invokedynamic x (IJ)Ljava/lang/String; bsm=a/j7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 7
      // 84: sipush 2278
      // 87: ldc2_w 105895055763092081
      // 8a: lload 1
      // 8b: lxor
      // 8c: invokedynamic x (IJ)Ljava/lang/String; bsm=a/j7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: aload 6
      // 93: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 98: areturn
      // try (10 -> 14): 15 a/Pl
      // try (13 -> 25): 25 a/Pl
   }

   static {
      a();
      long var0 = b ^ 102689530839536L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "V0µÿv\u009f9¹ñÀÂ×ÔÈÐ+\u0010\u0099UjEÁ=~Øæh~`Àâ\r´ rA0[§\u0084:v¸Fuóå\u0097ºGÊ\u009bB:ð¤¤w\u0096É\u0087\u008cÜ)\u00ad(";
      int var8 = "V0µÿv\u009f9¹ñÀÂ×ÔÈÐ+\u0010\u0099UjEÁ=~Øæh~`Àâ\r´ rA0[§\u0084:v¸Fuóå\u0097ºGÊ\u009bB:ð¤¤w\u0096É\u0087\u008cÜ)\u00ad(".length();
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
                     d = var9;
                     e = new ConcurrentHashMap();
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

                  var6 = "5\u0006HÅü\u001d/ÌÜ[fpÝ\u0098\u008eð ¹ÈF\u008bÌÒ\u001c\u0094Øéî\u0086b°ÃS\"\u000e\u001cäï\u0011\u001bM½ÌÜQº\u0097I\b";
                  var8 = "5\u0006HÅü\u001d/ÌÜ[fpÝ\u0098\u008eð ¹ÈF\u008bÌÒ\u001c\u0094Øéî\u0086b°ÃS\"\u000e\u001cäï\u0011\u001bM½ÌÜQº\u0097I\b".length();
                  var5 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25300;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/j7", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/j7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 3;
         case 1 -> 10;
         case 2 -> 59;
         case 3 -> 32;
         case 4 -> 54;
         case 5 -> 24;
         case 6 -> 0;
         case 7 -> 51;
         case 8 -> 6;
         case 9 -> 38;
         case 10 -> 18;
         case 11 -> 9;
         case 12 -> 29;
         case 13 -> 16;
         case 14 -> 20;
         case 15 -> 35;
         case 16 -> 48;
         case 17 -> 34;
         case 18 -> 2;
         case 19 -> 43;
         case 20 -> 7;
         case 21 -> 50;
         case 22 -> 40;
         case 23 -> 13;
         case 24 -> 49;
         case 25 -> 26;
         case 26 -> 53;
         case 27 -> 5;
         case 28 -> 23;
         case 29 -> 61;
         case 30 -> 41;
         case 31 -> 1;
         case 32 -> 42;
         case 33 -> 8;
         case 34 -> 45;
         case 35 -> 47;
         case 36 -> 63;
         case 37 -> 33;
         case 38 -> 39;
         case 39 -> 28;
         case 40 -> 56;
         case 41 -> 25;
         case 42 -> 52;
         case 43 -> 37;
         case 44 -> 60;
         case 45 -> 46;
         case 46 -> 58;
         case 47 -> 17;
         case 48 -> 36;
         case 49 -> 57;
         case 50 -> 15;
         case 51 -> 4;
         case 52 -> 55;
         case 53 -> 19;
         case 54 -> 31;
         case 55 -> 12;
         case 56 -> 22;
         case 57 -> 21;
         case 58 -> 30;
         case 59 -> 62;
         case 60 -> 44;
         case 61 -> 11;
         case 62 -> 27;
         default -> 14;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "6\"_\u000e";
      i[1] = "7Aw\u001e";
      i[2] = "W\u001a\tj";
      i[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      i[4] = void.class;
      k[4] = "java/lang/Void";
      i[5] = "87kC";
      i[6] = int.class;
      k[6] = "java/lang/Integer";
      i[7] = "05+Z\u0005\u0000;::\u0015d\u000e01>O";
      i[8] = "\\A{~\f<]J{va\u001ee\u0000ot\u001c-\u0014S`d\u0018W";
      i[9] = "\nU7a\u0000s\u0000UjQ\u0016L\u001bK32A1\t\ffQ\u00001[U2,\u0012v\u000e6";
      i[10] = "9\u0015r1?-8\u001er9R>\u0000Tf;/<q\u0007i++F:\u0015r+ :c\n`~R";
      i[11] = ".FaIjP|^zX\u0003D\u0015\u0006rMxW~_`\u0016?4";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, j7.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(510760507453731L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(510760507453731L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(510760507453731L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 242 && var8 != 164 && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/j7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
