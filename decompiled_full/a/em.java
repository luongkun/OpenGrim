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

public class em {
   private final sC b;
   private final int[] p;
   private final int m;
   private final int C;
   private static final long a = odd.aP(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[21];
   private static final String[] j = new String[21];

   em(sC var1, int[] var2, int var3, int var4) {
      this.b = var1;
      this.p = var2;
      this.m = var3;
      this.C = var4;
   }

   public int A() {
      return this.C;
   }

   public double r(int var1) {
      long var2 = a ^ 33331331185314L;
      long var4 = var2 ^ 27175382641591L;
      long var6 = var2 ^ 79547856267479L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 3458596094753018844L, var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = 0;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 3458430734725861077L, var2);
   }

   public double H(int var1) {
      long var2 = a ^ 95176995468218L;
      long var4 = var2 ^ 88475556749999L;
      long var6 = var2 ^ 660293673423L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -1808426068635788604L, var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = 1;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -1808590329691633715L, var2);
   }

   public double W(int var1) {
      long var2 = a ^ 83871258909343L;
      long var4 = var2 ^ 82051084110730L;
      long var6 = var2 ^ 28924172601578L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -8087843957340294175L, var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = 2;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -8087477042156704024L, var2);
   }

   public double u(int var1) {
      long var2 = a ^ 111951854330865L;
      long var4 = var2 ^ 109084110140132L;
      long var6 = var2 ^ 57004703019396L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -672129998879241585L, var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = 3;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -671691736572684410L, var2);
   }

   public double s(int var1) {
      long var2 = a ^ 28316045794828L;
      long var4 = var2 ^ 34252816715545L;
      long var6 = var2 ^ 87726657981561L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 5427225965152499570L, var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = 4;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 5427075035399367291L, var2);
   }

   public double V(int var1) {
      long var2 = a ^ 42505223043140L;
      long var4 = var2 ^ 35524909246801L;
      long var6 = var2 ^ 123837449038385L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -1361953873864863430L, var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = 5;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -1362083156517254093L, var2);
   }

   public double J(int var1) {
      long var2 = a ^ 40834299658478L;
      long var4 = var2 ^ 39327753949691L;
      long var6 = var2 ^ 126627891483291L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -7659675594778203760L, var2);
      int var10002 = b<"p">(25089, 4045471542987257203L ^ var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = var10002;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -7659801501981051751L, var2);
   }

   public double z(int var1) {
      long var2 = a ^ 126730246522633L;
      long var4 = var2 ^ 129353181779484L;
      long var6 = var2 ^ 41004266886524L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 1320693513213095543L, var2);
      int var10002 = b<"p">(6220, 1339254603037477083L ^ var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = var10002;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 1321170422600102782L, var2);
   }

   public double m(int var1) {
      long var2 = a ^ 111006854785543L;
      long var4 = var2 ^ 107829466069778L;
      long var6 = var2 ^ 56059787294834L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 4564992472459805561L, var2);
      int var10002 = b<"p">(8769, 48476550241263581L ^ var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = var10002;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 4565430426421878384L, var2);
   }

   public double v(int var1) {
      long var2 = a ^ 116404601575829L;
      long var4 = var2 ^ 122291741362304L;
      long var6 = var2 ^ 70193413737440L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -3690680804011904789L, var2);
      int var10002 = b<"p">(23039, 8799296105850968048L ^ var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = var10002;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -3690233821968847390L, var2);
   }

   public double C(int var1) {
      long var2 = a ^ 83095974820163L;
      long var4 = var2 ^ 85162879576150L;
      long var6 = var2 ^ 32551181691702L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 3179034535705088061L, var2);
      int var10002 = b<"p">(31084, 1830208551920228274L ^ var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = var10002;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 3179406845316484404L, var2);
   }

   public double Z(int var1) {
      long var2 = a ^ 120390795652009L;
      long var4 = var2 ^ 118306614491836L;
      long var6 = var2 ^ 65382438894044L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 9147960918493283031L, var2);
      int var10002 = b<"p">(15829, 6621454620191539683L ^ var2);
      var10005 = new Object[]{null, null, var4};
      var10005[1] = var10002;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 9148397729907253214L, var2);
   }

   public double B(int var1) {
      long var2 = a ^ 8366573945650L;
      long var4 = var2 ^ 89689071259975L;
      long var6 = var2 ^ 5979346650395L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var4};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -7606721497809147316L, var2);
      var10005 = new Object[]{null, null, var6};
      var10005[1] = 0;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -7608310462523611039L, var2);
   }

   public double k(int var1) {
      long var2 = a ^ 25787559675936L;
      long var4 = var2 ^ 72007303895637L;
      long var6 = var2 ^ 23776673385993L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var4};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 2124977702837199198L, var2);
      var10005 = new Object[]{null, null, var6};
      var10005[1] = 1;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 2124512780871197555L, var2);
   }

   public double K(int var1) {
      long var2 = a ^ 102804980319094L;
      long var4 = var2 ^ 12685282758915L;
      long var6 = var2 ^ 104917262599519L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var4};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, -3014274833845556728L, var2);
      var10005 = new Object[]{null, null, var6};
      var10005[1] = 2;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, -3013607533578672091L, var2);
   }

   public double R(int var1) {
      long var2 = a ^ 116669779717112L;
      long var4 = var2 ^ 66064907385229L;
      long var6 = var2 ^ 115412729130449L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var4};
      var10005[0] = var1;
      int var10001 = c<"I">(this, var10005, 4514034671921627782L, var2);
      var10005 = new Object[]{null, null, var6};
      var10005[1] = 3;
      var10005[0] = var10001;
      return c<"I">(var10000, var10005, 4513649671897989291L, var2);
   }

   public float O(int var1) {
      long var2 = a ^ 123690783304359L;
      long var4 = var2 ^ 92370898287494L;
      long var6 = var2 ^ 42290976651474L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10002 = c<"I">(this, var10005, -1678965289106471L, var2);
      var10005 = new Object[]{null, null, 0};
      var10005[1] = var10002;
      var10005[0] = var4;
      return c<"I">(var10000, var10005, -1193515092136379L, var2);
   }

   public float u(int var1) {
      long var2 = a ^ 28469943450301L;
      long var4 = var2 ^ 67729142492060L;
      long var6 = var2 ^ 87879582558408L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10002 = c<"I">(this, var10005, 3449864408563749827L, var2);
      var10005 = new Object[]{null, null, 1};
      var10005[1] = var10002;
      var10005[0] = var4;
      return c<"I">(var10000, var10005, 3450226920670166623L, var2);
   }

   public float G(int var1) {
      long var2 = a ^ 25836333408054L;
      long var4 = var2 ^ 56086818098711L;
      long var6 = var2 ^ 71978801761603L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10002 = c<"I">(this, var10005, 750816895607813704L, var2);
      var10005 = new Object[]{null, null, 2};
      var10005[1] = var10002;
      var10005[0] = var4;
      return c<"I">(var10000, var10005, 750594263001914324L, var2);
   }

   public float o(int var1) {
      long var2 = a ^ 532410175625L;
      long var4 = var2 ^ 39609022644648L;
      long var6 = var2 ^ 95049061630716L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      int var10002 = c<"I">(this, var10005, 420093678669249015L, var2);
      var10005 = new Object[]{null, null, 3};
      var10005[1] = var10002;
      var10005[0] = var4;
      return c<"I">(var10000, var10005, 420438428485407851L, var2);
   }

   public double T(int var1) {
      long var2 = a ^ 109239371377341L;
      long var4 = var2 ^ 27099426827450L;
      long var6 = var2 ^ 58634465556680L;
      sC var10000 = this.b;
      Object[] var10005 = new Object[]{null, var6};
      var10005[0] = var1;
      Object[] var10004 = new Object[]{null, c<"I">(this, var10005, -4620662602441948221L, var2)};
      var10004[0] = var4;
      return c<"I">(var10000, var10004, -4620335092381248858L, var2);
   }

   private int d(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/em.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -7894400558438287189
      // 20: lload 2
      // 21: invokedynamic ë (JJ)[La/AY; bsm=a/em.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 5
      // 28: getstatic a/em.U Z
      // 2b: aload 5
      // 2d: ifnonnull cb
      // 30: ifne bf
      // 33: goto 40
      // 36: ldc2_w -7892958553387328668
      // 39: lload 2
      // 3a: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/em.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: iload 4
      // 42: lload 2
      // 43: lconst_1
      // 44: lcmp
      // 45: ifle 6c
      // 48: aload 5
      // 4a: ifnonnull 6c
      // 4d: goto 5a
      // 50: ldc2_w -7892958553387328668
      // 53: lload 2
      // 54: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/em.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: iflt 85
      // 5d: goto 6a
      // 60: ldc2_w -7892958553387328668
      // 63: lload 2
      // 64: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/em.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: iload 4
      // 6c: aload 5
      // 6e: ifnonnull cb
      // 71: aload 0
      // 72: getfield a/em.C I
      // 75: if_icmplt bf
      // 78: goto 85
      // 7b: ldc2_w -7892958553387328668
      // 7e: lload 2
      // 7f: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/em.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: new java/lang/AssertionError
      // 88: dup
      // 89: iload 4
      // 8b: aload 0
      // 8c: getfield a/em.C I
      // 8f: sipush 8650
      // 92: ldc2_w 8720544330540832683
      // 95: lload 2
      // 96: lxor
      // 97: invokedynamic i (IJ)Ljava/lang/String; bsm=a/em.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: dup_x2
      // 9d: pop
      // 9e: sipush 21453
      // a1: ldc2_w 4958258714146219437
      // a4: lload 2
      // a5: lxor
      // a6: invokedynamic i (IJ)Ljava/lang/String; bsm=a/em.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: swap
      // ac: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // b1: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // b4: athrow
      // b5: ldc2_w -7892958553387328668
      // b8: lload 2
      // b9: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/em.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: aload 0
      // c0: getfield a/em.p [I
      // c3: aload 0
      // c4: getfield a/em.m I
      // c7: iload 4
      // c9: iadd
      // ca: iaload
      // cb: ireturn
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 38): 39 a/Pl
      // try (31 -> 44): 45 a/Pl
      // try (50 -> 55): 56 a/Pl
      // try (52 -> 81): 81 a/Pl
   }

   static {
      a();
      long var11 = a ^ 125932529010541L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "é\n\u0000\\[üü\u0097\u001b\u000b\u001c÷\u0095\u0095¤v^}û\bØÄx; \u0095ÑØ\u0097©»Ë\u008c5¢\u0095}ÌÁN¾w\u001btøMÜ\u001b$LÚTa\u008aô\u008aÐ";
      int var19 = "é\n\u0000\\[üü\u0097\u001b\u000b\u001c÷\u0095\u0095¤v^}û\bØÄx; \u0095ÑØ\u0097©»Ë\u008c5¢\u0095}ÌÁN¾w\u001btøMÜ\u001b$LÚTa\u008aô\u008aÐ"
         .length();
      char var16 = 24;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var32 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var32;
         if ((var15 += var16) >= var19) {
            c = var20;
            d = new ConcurrentHashMap();
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[6];
            int var3 = 0;
            String var4 = "N-ä0FQ\u0087\u0002v»\u0018H^\u009bß±.\u00adÖ#b°+FFM»X\u008bQ\u00049";
            int var5 = "N-ä0FQ\u0087\u0002v»\u0018H^\u009bß±.\u00adÖ#b°+FFM»X\u008bQ\u00049".length();
            byte var2 = 0;

            label47:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var26[var10001] = var40;
                        if (var2 >= var5) {
                           f = var6;
                           g = new ConcurrentHashMap();

                           label36: {
                              try {
                                 if (!em.class.desiredAssertionStatus()) {
                                    var27 = true;
                                    break label36;
                                 }
                              } catch (Pl var22) {
                                 throw a(var22);
                              }

                              var27 = false;
                           }

                           U = var27;
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var40;
                        if (var2 < var5) {
                           continue label47;
                        }

                        var4 = "CÄí¬\u0080ú\u0080¨rÏE½\u0087«QÍ";
                        var5 = "CÄí¬\u0080ú\u0080¨rÏE½\u0087«QÍ".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25621;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/em", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/em" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 711;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/em", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/em" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 24;
         case 2 -> 23;
         case 3 -> 34;
         case 4 -> 63;
         case 5 -> 8;
         case 6 -> 52;
         case 7 -> 32;
         case 8 -> 7;
         case 9 -> 46;
         case 10 -> 49;
         case 11 -> 41;
         case 12 -> 3;
         case 13 -> 5;
         case 14 -> 40;
         case 15 -> 59;
         case 16 -> 36;
         case 17 -> 50;
         case 18 -> 29;
         case 19 -> 1;
         case 20 -> 47;
         case 21 -> 10;
         case 22 -> 25;
         case 23 -> 27;
         case 24 -> 16;
         case 25 -> 31;
         case 26 -> 60;
         case 27 -> 53;
         case 28 -> 45;
         case 29 -> 17;
         case 30 -> 58;
         case 31 -> 30;
         case 32 -> 38;
         case 33 -> 15;
         case 34 -> 0;
         case 35 -> 22;
         case 36 -> 42;
         case 37 -> 28;
         case 38 -> 20;
         case 39 -> 55;
         case 40 -> 18;
         case 41 -> 54;
         case 42 -> 13;
         case 43 -> 43;
         case 44 -> 39;
         case 45 -> 21;
         case 46 -> 12;
         case 47 -> 33;
         case 48 -> 26;
         case 49 -> 14;
         case 50 -> 35;
         case 51 -> 2;
         case 52 -> 56;
         case 53 -> 51;
         case 54 -> 11;
         case 55 -> 61;
         case 56 -> 4;
         case 57 -> 6;
         case 58 -> 57;
         case 59 -> 44;
         case 60 -> 48;
         case 61 -> 9;
         case 62 -> 62;
         default -> 19;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "A'>N";
      i[1] = "\u000b\u0013Jj\u0012]~3Ae\u0003\u0012\u001f=Jn\u0007Hk";
      i[2] = double.class;
      j[2] = "java/lang/Double";
      i[3] = "ZX\u007fQ";
      i[4] = "<:Yz|6I\u001aRumy(\u0014Y~i#\\";
      i[5] = int.class;
      j[5] = "java/lang/Integer";
      i[6] = "_#,G6\u000f*\u0003'H'@K\r,C#\u001a?";
      i[7] = float.class;
      j[7] = "java/lang/Float";
      i[8] = "]JD<Kb(jO3Z-IdD8^w=";
      i[9] = ">i.\u001d\u0000VKI%\u0012\u0011\u0019*G.\u0019\u0015C^";
      i[10] = "hSe<";
      i[11] = "F Dm";
      i[12] = "\u000f\u0012H \u0017!o";
      i[13] = "we\fQ\bB|j\u001d\u001eiLwa\u0019D";
      i[14] = "\u000e`+]\u0015iZ)??\r\u0003\n70E\u000ffK-(Qt:Z96_H2Mk-?";
      i[15] = "\u0015340K\rEc#7p\u0016/13:HBIj=w\r\u007f\u0010`m2M\u0019Kn wp";
      i[16] = "}>it'o.,b3F:Brc(<9%x(1~_";
      i[17] = "M0=[Dt\u0019y)9J\u001eIg&C^{\b}>W%'\u0019i Y\u0019/\u000e;;9";
      i[18] = "\u0010\"\u001diGyDk\t\u000bc\u0013\u0014u\u0006q]vUo\u001ee&*D{\u0000k\u001a\"S)\u001b\u000b";
      i[19] = "\u001a*)3tVNc=QK<\u001e}2+nY_g*?\u0015\u0001\u0019b>0dS\u0010p3Q";
      i[20] = "\n\u0003-7|\u0007ZS:0G\u00190\u0000#m=\u000eUA9u)u\f\u0007817\tOW$`G";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, em.class.getClassLoader());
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

      String var6 = j[var4];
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
            var12 = b(929020206928815L, 0L);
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

      String var6 = j[var4];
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
            var23 = b(929020206928815L, 0L);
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
            var23 = b(929020206928815L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 'y' && var8 != 199 && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/em" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
