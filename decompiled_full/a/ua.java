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

public class ua extends xC {
   private final bZ j;
   private final ri G;
   private final ri n;
   private final ri h;
   private final b0 c;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] k;

   public ua() {
      long var1 = a ^ 24101732309503L;
      super(eu.B(a<"n">(20734, 2307811724148693444L ^ var1), false, zO.z));
      this.j = new bZ(
         this,
         b<"n">(
            new int[]{
               a<"n">(9863, 5183619039045824430L ^ var1),
               a<"n">(7566, 3119817043005707447L ^ var1),
               a<"n">(2774, 7530768204021203956L ^ var1),
               a<"n">(18692, 2790567890749898786L ^ var1)
            },
            -3961744471405581787L,
            var1
         )
      );
      bZ var10003 = this.j;
      int[] var10004 = new int[a<"n">(27819, 646056794447275414L ^ var1)];
      var10004[0] = a<"n">(10197, 4268474283652329210L ^ var1);
      var10004[1] = a<"n">(12129, 6540526146669782594L ^ var1);
      var10004[2] = a<"n">(12129, 6540526146669782594L ^ var1);
      var10004[3] = a<"n">(4089, 6956271531087070936L ^ var1);
      var10004[4] = a<"n">(26998, 2617220324465074253L ^ var1);
      var10004[5] = a<"n">(9275, 5724382560363130120L ^ var1);
      var10004[a<"n">(17321, 6788805992145799820L ^ var1)] = a<"n">(18692, 2790567890749898786L ^ var1);
      var10004[a<"n">(22177, 799770560756113295L ^ var1)] = a<"n">(26031, 2093040514889378974L ^ var1);
      var10004[a<"n">(27158, 2564337483014005565L ^ var1)] = a<"n">(506, 2451741649241639122L ^ var1);
      this.G = new ri(var10003, b<"n">(var10004, -3961744471405581787L, var1));
      var10003 = this.j;
      var10004 = new int[a<"n">(10818, 567737894327886716L ^ var1)];
      var10004[0] = a<"n">(3897, 1052417282216494603L ^ var1);
      var10004[1] = a<"n">(28866, 4981682069128051198L ^ var1);
      var10004[2] = a<"n">(12129, 6540526146669782594L ^ var1);
      var10004[3] = a<"n">(29236, 1395768401807375115L ^ var1);
      var10004[4] = a<"n">(4089, 6956271531087070936L ^ var1);
      var10004[5] = a<"n">(13467, 6067527776303627707L ^ var1);
      var10004[a<"n">(17321, 6788805992145799820L ^ var1)] = a<"n">(18692, 2790567890749898786L ^ var1);
      var10004[a<"n">(22177, 799770560756113295L ^ var1)] = a<"n">(15942, 4886223055149709154L ^ var1);
      var10004[a<"n">(27158, 2564337483014005565L ^ var1)] = a<"n">(32374, 1677565353337059162L ^ var1);
      var10004[a<"n">(27819, 646056794447275414L ^ var1)] = a<"n">(7566, 3119817043005707447L ^ var1);
      var10004[a<"n">(16529, 2395149590750710198L ^ var1)] = a<"n">(28866, 4981682069128051198L ^ var1);
      var10004[a<"n">(24021, 3158930471519212799L ^ var1)] = a<"n">(506, 2451741649241639122L ^ var1);
      this.n = new ri(var10003, b<"n">(var10004, -3961744471405581787L, var1));
      var10003 = this.j;
      var10004 = new int[a<"n">(283, 3516058584738924589L ^ var1)];
      var10004[0] = a<"n">(7120, 5222461913161798368L ^ var1);
      var10004[1] = a<"n">(32374, 1677565353337059162L ^ var1);
      var10004[2] = a<"n">(18692, 2790567890749898786L ^ var1);
      var10004[3] = a<"n">(21909, 7083308802439535777L ^ var1);
      var10004[4] = a<"n">(11237, 6322065728659137224L ^ var1);
      var10004[5] = a<"n">(32203, 7703265802791089395L ^ var1);
      var10004[a<"n">(17321, 6788805992145799820L ^ var1)] = a<"n">(11237, 6322065728659137224L ^ var1);
      var10004[a<"n">(22177, 799770560756113295L ^ var1)] = a<"n">(18692, 2790567890749898786L ^ var1);
      var10004[a<"n">(27158, 2564337483014005565L ^ var1)] = a<"n">(2774, 7530768204021203956L ^ var1);
      var10004[a<"n">(27819, 646056794447275414L ^ var1)] = a<"n">(4089, 6956271531087070936L ^ var1);
      var10004[a<"n">(16529, 2395149590750710198L ^ var1)] = a<"n">(7120, 5222461913161798368L ^ var1);
      var10004[a<"n">(24021, 3158930471519212799L ^ var1)] = a<"n">(12129, 6540526146669782594L ^ var1);
      var10004[a<"n">(10818, 567737894327886716L ^ var1)] = a<"n">(7566, 3119817043005707447L ^ var1);
      var10004[a<"n">(15080, 3024271646285214687L ^ var1)] = a<"n">(9275, 5724382560363130120L ^ var1);
      var10004[a<"n">(14419, 4449540963345150310L ^ var1)] = a<"n">(506, 2451741649241639122L ^ var1);
      this.h = new ri(var10003, b<"n">(var10004, -3961744471405581787L, var1));
      this.c = new b0(
         this,
         b<"n">(
            new int[]{
               a<"n">(7120, 5222461913161798368L ^ var1),
               a<"n">(12129, 6540526146669782594L ^ var1),
               a<"n">(7566, 3119817043005707447L ^ var1),
               a<"n">(9275, 5724382560363130120L ^ var1),
               a<"n">(506, 2451741649241639122L ^ var1)
            },
            -3961744471405581787L,
            var1
         )
      );
   }

   @EventHandler
   public native void E(Yy var1);

   static {
      Loader.initClass(ua.class);
      _907a6bf89ac49199f2352943591eb2bd();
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

   private static native void _907a6bf89ac49199f2352943591eb2bd();
}
