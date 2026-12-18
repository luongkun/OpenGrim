package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class h7 extends xC implements F5 {
   private final AQ b;
   private final AQ I;
   private final bN v;
   private final AQ U;
   private final bN F;
   private final bE G;
   private final PW l;
   private mz O;
   private nI k;
   private mz Z;
   private W5 V;
   private float A;
   private boolean N;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public h7() {
      long var1 = a ^ 58861204537744L;
      super(eu.B(a<"z">(992, 2224278418257710584L ^ var1), false, zO.P).A(false));
      int[] var10004 = new int[a<"z">(31624, 2941545826488808844L ^ var1)];
      var10004[0] = a<"z">(23830, 7832771215525303055L ^ var1);
      var10004[1] = a<"z">(21184, 3809470808962391286L ^ var1);
      var10004[2] = a<"z">(15276, 9076618008627393977L ^ var1);
      var10004[3] = a<"z">(533, 1202248321310428200L ^ var1);
      var10004[4] = a<"z">(28788, 8957730181974163042L ^ var1);
      var10004[5] = a<"z">(30895, 4496994254563047073L ^ var1);
      var10004[a<"z">(30989, 6022107630114961210L ^ var1)] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[a<"z">(31782, 1945827015661810233L ^ var1)] = a<"z">(22140, 5271093940364367996L ^ var1);
      var10004[a<"z">(19106, 5192627371586995365L ^ var1)] = a<"z">(17971, 8524156440897210422L ^ var1);
      var10004[a<"z">(8284, 890176034893180527L ^ var1)] = a<"z">(11029, 7165861269686363423L ^ var1);
      var10004[a<"z">(9212, 4884028540281826810L ^ var1)] = a<"z">(22140, 5271093940364367996L ^ var1);
      var10004[a<"z">(27268, 117000710085076155L ^ var1)] = a<"z">(31878, 3097148743440855695L ^ var1);
      var10004[a<"z">(3554, 5568494000138945526L ^ var1)] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[a<"z">(30792, 1538799151707878986L ^ var1)] = a<"z">(30895, 4496994254563047073L ^ var1);
      var10004[a<"z">(1618, 8757213041105242202L ^ var1)] = a<"z">(17971, 8524156440897210422L ^ var1);
      var10004[a<"z">(28986, 2432024396002426683L ^ var1)] = a<"z">(8012, 5534974758062821711L ^ var1);
      var10004[a<"z">(20880, 8477792884218290048L ^ var1)] = a<"z">(21184, 3809470808962391286L ^ var1);
      var10004[a<"z">(6909, 2242715510496433359L ^ var1)] = a<"z">(13924, 6237043856947918928L ^ var1);
      var10004[a<"z">(7182, 5341446226574086685L ^ var1)] = a<"z">(30004, 6731213256143043387L ^ var1);
      this.b = (AQ)b<"¤">(new AQ(this, b<"ß">(var10004, -4421918587117079461L, var1)), false, -4413675978321883111L, var1);
      this.I = (AQ)b<"¤">(
         new AQ(
            this,
            b<"ß">(
               new int[]{
                  a<"z">(7641, 5226412707466417095L ^ var1),
                  a<"z">(1259, 8939049006663994074L ^ var1),
                  a<"z">(30895, 4496994254563047073L ^ var1),
                  a<"z">(15276, 9076618008627393977L ^ var1),
                  a<"z">(10285, 469219840492873249L ^ var1)
               },
               -4421918587117079461L,
               var1
            )
         ),
         false,
         -4413675978321883111L,
         var1
      );
      var10004 = new int[a<"z">(30792, 1538799151707878986L ^ var1)];
      var10004[0] = a<"z">(7641, 5226412707466417095L ^ var1);
      var10004[1] = a<"z">(1259, 8939049006663994074L ^ var1);
      var10004[2] = a<"z">(30895, 4496994254563047073L ^ var1);
      var10004[3] = a<"z">(15276, 9076618008627393977L ^ var1);
      var10004[4] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[5] = a<"z">(22140, 5271093940364367996L ^ var1);
      var10004[a<"z">(30989, 6022107630114961210L ^ var1)] = a<"z">(7641, 5226412707466417095L ^ var1);
      var10004[a<"z">(31782, 1945827015661810233L ^ var1)] = a<"z">(533, 1202248321310428200L ^ var1);
      var10004[a<"z">(19106, 5192627371586995365L ^ var1)] = a<"z">(8012, 5534974758062821711L ^ var1);
      var10004[a<"z">(8284, 890176034893180527L ^ var1)] = a<"z">(25125, 8968254604460747792L ^ var1);
      var10004[a<"z">(9212, 4884028540281826810L ^ var1)] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[a<"z">(27268, 117000710085076155L ^ var1)] = a<"z">(13924, 6237043856947918928L ^ var1);
      var10004[a<"z">(3554, 5568494000138945526L ^ var1)] = a<"z">(15276, 9076618008627393977L ^ var1);
      this.v = b<"¤">(
         b<"¤">(
            b<"¤">(b<"¤">(new bN(this, b<"ß">(var10004, -4421918587117079461L, var1)), 1.0, -4414376747178511330L, var1), 1.0, -4414333030614508446L, var1),
            1000.0,
            -4414652995090086035L,
            var1
         ),
         17.0,
         -4415263826660412591L,
         var1
      );
      var10004 = new int[a<"z">(3554, 5568494000138945526L ^ var1)];
      var10004[0] = a<"z">(7254, 1339957876698616388L ^ var1);
      var10004[1] = a<"z">(1259, 8939049006663994074L ^ var1);
      var10004[2] = a<"z">(13924, 6237043856947918928L ^ var1);
      var10004[3] = a<"z">(17971, 8524156440897210422L ^ var1);
      var10004[4] = a<"z">(22140, 5271093940364367996L ^ var1);
      var10004[5] = a<"z">(23830, 7832771215525303055L ^ var1);
      var10004[a<"z">(30989, 6022107630114961210L ^ var1)] = a<"z">(21184, 3809470808962391286L ^ var1);
      var10004[a<"z">(31782, 1945827015661810233L ^ var1)] = a<"z">(15276, 9076618008627393977L ^ var1);
      var10004[a<"z">(19106, 5192627371586995365L ^ var1)] = a<"z">(533, 1202248321310428200L ^ var1);
      var10004[a<"z">(8284, 890176034893180527L ^ var1)] = a<"z">(28788, 8957730181974163042L ^ var1);
      var10004[a<"z">(9212, 4884028540281826810L ^ var1)] = a<"z">(30895, 4496994254563047073L ^ var1);
      var10004[a<"z">(27268, 117000710085076155L ^ var1)] = a<"z">(10285, 469219840492873249L ^ var1);
      this.U = (AQ)b<"¤">(new AQ(this, b<"ß">(var10004, -4421918587117079461L, var1)), false, -4413675978321883111L, var1);
      var10004 = new int[a<"z">(28986, 2432024396002426683L ^ var1)];
      var10004[0] = a<"z">(23830, 7832771215525303055L ^ var1);
      var10004[1] = a<"z">(21184, 3809470808962391286L ^ var1);
      var10004[2] = a<"z">(15276, 9076618008627393977L ^ var1);
      var10004[3] = a<"z">(533, 1202248321310428200L ^ var1);
      var10004[4] = a<"z">(28788, 8957730181974163042L ^ var1);
      var10004[5] = a<"z">(30895, 4496994254563047073L ^ var1);
      var10004[a<"z">(30989, 6022107630114961210L ^ var1)] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[a<"z">(31782, 1945827015661810233L ^ var1)] = a<"z">(22140, 5271093940364367996L ^ var1);
      var10004[a<"z">(19106, 5192627371586995365L ^ var1)] = a<"z">(7641, 5226412707466417095L ^ var1);
      var10004[a<"z">(8284, 890176034893180527L ^ var1)] = a<"z">(533, 1202248321310428200L ^ var1);
      var10004[a<"z">(9212, 4884028540281826810L ^ var1)] = a<"z">(8012, 5534974758062821711L ^ var1);
      var10004[a<"z">(27268, 117000710085076155L ^ var1)] = a<"z">(25125, 8968254604460747792L ^ var1);
      var10004[a<"z">(3554, 5568494000138945526L ^ var1)] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[a<"z">(30792, 1538799151707878986L ^ var1)] = a<"z">(13924, 6237043856947918928L ^ var1);
      var10004[a<"z">(1618, 8757213041105242202L ^ var1)] = a<"z">(15276, 9076618008627393977L ^ var1);
      this.F = b<"¤">(
         b<"¤">(
            b<"¤">(b<"¤">(new bN(this, b<"ß">(var10004, -4421918587117079461L, var1)), 1.0, -4414376747178511330L, var1), 1.0, -4414333030614508446L, var1),
            1000.0,
            -4414652995090086035L,
            var1
         ),
         17.0,
         -4415263826660412591L,
         var1
      );
      var10004 = new int[a<"z">(9212, 4884028540281826810L ^ var1)];
      var10004[0] = a<"z">(6773, 5819086489218225257L ^ var1);
      var10004[1] = a<"z">(533, 1202248321310428200L ^ var1);
      var10004[2] = a<"z">(11029, 7165861269686363423L ^ var1);
      var10004[3] = a<"z">(8012, 5534974758062821711L ^ var1);
      var10004[4] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[5] = a<"z">(30895, 4496994254563047073L ^ var1);
      var10004[a<"z">(30989, 6022107630114961210L ^ var1)] = a<"z">(22140, 5271093940364367996L ^ var1);
      var10004[a<"z">(31782, 1945827015661810233L ^ var1)] = a<"z">(18969, 3147304353410597906L ^ var1);
      var10004[a<"z">(19106, 5192627371586995365L ^ var1)] = a<"z">(10285, 469219840492873249L ^ var1);
      var10004[a<"z">(8284, 890176034893180527L ^ var1)] = a<"z">(30004, 6731213256143043387L ^ var1);
      this.G = b<"¤">(new bE(this, b<"ß">(var10004, -4421918587117079461L, var1)), b<"M">(-4422007384431133147L, var1), -4415730559643258281L, var1);
      this.l = new PW(this, b<"M">(-4414445383317113271L, var1), true);
      this.O = b<"M">(-4415157789432220171L, var1);
      this.Z = b<"M">(-4415157789432220171L, var1);
      this.V = null;
      b<"¤">(this.F, this.U::f, -4422372272043587031L, var1);
      b<"¤">(this.v, this.I::f, -4422372272043587031L, var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void M(Yr var1);

   @EventHandler
   public native void I(Yo var1);

   private native void k(long var1);

   @EventHandler
   public native void H(Y5 var1);

   @Override
   public native @Nullable oD f(cC var1);

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/h7.a J
      // 03: ldc2_w 78798969338584
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 93533262776677
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -5047378397717027372
      // 16: lload 4
      // 18: invokedynamic ß (JJ)[I bsm=a/h7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: aload 0
      // 20: aload 8
      // 22: ifnonnull 4d
      // 25: ldc2_w -5050286001071424838
      // 28: lload 4
      // 2a: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=a/h7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifne 4c
      // 32: goto 40
      // 35: ldc2_w -5049710698000523860
      // 38: lload 4
      // 3a: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/h7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: return
      // 41: ldc2_w -5049710698000523860
      // 44: lload 4
      // 46: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/h7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: getfield a/h7.V La/W5;
      // 50: ifnonnull 5f
      // 53: return
      // 54: ldc2_w -5049710698000523860
      // 57: lload 4
      // 59: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/h7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 3
      // 60: aload 0
      // 61: lload 6
      // 63: aload 2
      // 64: invokedynamic run (La/h7;JLa/J;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/h7.lambda$submit$0 (JLa/J;)V, ()V ]
      // 69: ldc2_w -5046406568689438366
      // 6c: lload 4
      // 6e: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/h7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: return
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 27 a/Pl
      // try (32 -> 35): 35 a/Pl
   }

   private native void V(Object[] var1);

   private native boolean c(long var1, YW var3);

   private native void S(Object[] var1);

   private native void s(Object[] var1);

   static {
      Loader.initClass(h7.class);
      _c4be5b8fa1b8d820bd6afbeb9056467e();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _c4be5b8fa1b8d820bd6afbeb9056467e();
}
