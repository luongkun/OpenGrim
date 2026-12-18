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
import lombok.Generated;
import native.Loader;

public class eu {
   private final int I;
   private final boolean S;
   private final zO y;
   private fS r;
   private boolean f;
   private boolean j;
   private String p;
   private static String[] D;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] g;

   public static native eu B(int var0, boolean var1, zO var2);

   private eu(int var1, boolean var2, long var3, zO var5) {
      var3 = a ^ var3;
      super();
      this.r = b<"À">(-2112030552296876874L, var3);
      this.f = (boolean)a<"z">(11186, 7105201870520563549L ^ var3);
      int[] var10001 = new int[a<"z">(16161, 3558586010988159967L ^ var3)];
      var10001[0] = a<"z">(11420, 5683068125604753484L ^ var3);
      var10001[1] = a<"z">(28416, 6742940258615555064L ^ var3);
      var10001[2] = a<"z">(14769, 7872433893062190411L ^ var3);
      var10001[3] = a<"z">(18785, 2040978168563750295L ^ var3);
      var10001[4] = a<"z">(25581, 8017131966110400319L ^ var3);
      var10001[5] = a<"z">(30059, 7271599959585057155L ^ var3);
      var10001[a<"z">(19580, 3017129227729358999L ^ var3)] = a<"z">(14394, 1039475186786116839L ^ var3);
      var10001[a<"z">(16499, 2199160534476479663L ^ var3)] = a<"z">(24136, 5608732547728720529L ^ var3);
      var10001[a<"z">(6694, 3121001906023335661L ^ var3)] = a<"z">(31886, 5615677338743595132L ^ var3);
      var10001[a<"z">(5671, 2230101782999534296L ^ var3)] = a<"z">(30795, 1535232628287890563L ^ var3);
      var10001[a<"z">(22585, 8825042507926357192L ^ var3)] = a<"z">(2028, 3217512913415412520L ^ var3);
      var10001[a<"z">(22099, 4044705941674904213L ^ var3)] = a<"z">(14394, 1039475186786116839L ^ var3);
      var10001[a<"z">(264, 4847599905347902920L ^ var3)] = a<"z">(25581, 8017131966110400319L ^ var3);
      var10001[a<"z">(14941, 6725727160322565801L ^ var3)] = a<"z">(14769, 7872433893062190411L ^ var3);
      var10001[a<"z">(25512, 1210297994149494598L ^ var3)] = a<"z">(18785, 2040978168563750295L ^ var3);
      var10001[a<"z">(19853, 6325526161610854763L ^ var3)] = a<"z">(25581, 8017131966110400319L ^ var3);
      var10001[a<"z">(22392, 6018083414303361961L ^ var3)] = a<"z">(10950, 6453718977588114997L ^ var3);
      var10001[a<"z">(3858, 6992135153399763941L ^ var3)] = a<"z">(17361, 1033410978811862834L ^ var3);
      var10001[a<"z">(19109, 6911593534060975705L ^ var3)] = a<"z">(31886, 5615677338743595132L ^ var3);
      var10001[a<"z">(6490, 5625072719006172595L ^ var3)] = a<"z">(25581, 8017131966110400319L ^ var3);
      var10001[a<"z">(11118, 8658759266646538153L ^ var3)] = a<"z">(18785, 2040978168563750295L ^ var3);
      var10001[a<"z">(10547, 5323474867643364818L ^ var3)] = a<"z">(30795, 1535232628287890563L ^ var3);
      var10001[a<"z">(2617, 5607215114969618139L ^ var3)] = a<"z">(23283, 2172162139107247635L ^ var3);
      var10001[a<"z">(20359, 6086673783653225338L ^ var3)] = a<"z">(23283, 2172162139107247635L ^ var3);
      var10001[a<"z">(22030, 1451125821032090346L ^ var3)] = a<"z">(17361, 1033410978811862834L ^ var3);
      var10001[a<"z">(16173, 1367145220085883890L ^ var3)] = a<"z">(2028, 3217512913415412520L ^ var3);
      var10001[a<"z">(2010, 1640953681784970019L ^ var3)] = a<"z">(31886, 5615677338743595132L ^ var3);
      var10001[a<"z">(8356, 8827735597776256114L ^ var3)] = a<"z">(14394, 1039475186786116839L ^ var3);
      var10001[a<"z">(17931, 8010023238651861697L ^ var3)] = a<"z">(16716, 7616993166977228182L ^ var3);
      var10001[a<"z">(14117, 1044157505866968008L ^ var3)] = a<"z">(25581, 8017131966110400319L ^ var3);
      var10001[a<"z">(24914, 3504057527366516135L ^ var3)] = a<"z">(13325, 2490187554998724824L ^ var3);
      var10001[a<"z">(11626, 8061621541079331206L ^ var3)] = a<"z">(14769, 7872433893062190411L ^ var3);
      var10001[a<"z">(25581, 8017131966110400319L ^ var3)] = a<"z">(31886, 5615677338743595132L ^ var3);
      var10001[a<"z">(11774, 6156227951634624809L ^ var3)] = a<"z">(28416, 6742940258615555064L ^ var3);
      var10001[a<"z">(1711, 8333932858055268988L ^ var3)] = a<"z">(25581, 8017131966110400319L ^ var3);
      var10001[a<"z">(22824, 7052917239063987681L ^ var3)] = a<"z">(9234, 5994070834138822864L ^ var3);
      var10001[a<"z">(12137, 9095583853477966764L ^ var3)] = a<"z">(31886, 5615677338743595132L ^ var3);
      var10001[a<"z">(24870, 2743467912671329765L ^ var3)] = a<"z">(2028, 3217512913415412520L ^ var3);
      var10001[a<"z">(23053, 941707423541806826L ^ var3)] = a<"z">(14394, 1039475186786116839L ^ var3);
      var10001[a<"z">(17353, 2704380381116423980L ^ var3)] = a<"z">(24136, 5608732547728720529L ^ var3);
      var10001[a<"z">(31728, 1079133319163963198L ^ var3)] = a<"z">(25751, 317481600159774796L ^ var3);
      var10001[a<"z">(22607, 7296270618217202843L ^ var3)] = a<"z">(25581, 8017131966110400319L ^ var3);
      var10001[a<"z">(1618, 5514389133080926860L ^ var3)] = a<"z">(27717, 3988148727290917045L ^ var3);
      var10001[a<"z">(30942, 5697388002912658463L ^ var3)] = a<"z">(2028, 3217512913415412520L ^ var3);
      var10001[a<"z">(22114, 3762090366931225274L ^ var3)] = a<"z">(17361, 1033410978811862834L ^ var3);
      var10001[a<"z">(22722, 1028403938853766201L ^ var3)] = a<"z">(17361, 1033410978811862834L ^ var3);
      var10001[a<"z">(13247, 767647927410700117L ^ var3)] = a<"z">(30059, 7271599959585057155L ^ var3);
      this.p = b<"Ï">(var10001, -2111297964419471018L, var3).toString();
      this.I = var1;
      this.S = var2;
      this.y = var5;
   }

   @Generated
   public native int j();

   @Generated
   public native boolean d();

   @Generated
   public native zO v();

   @Generated
   public native fS k();

   @Generated
   public native boolean K();

   @Generated
   public native boolean M();

   @Generated
   public native String S();

   @Generated
   public native eu E(fS var1);

   @Generated
   public native eu A(boolean var1);

   @Generated
   public native eu Y(boolean var1);

   @Generated
   public native eu G(String var1);

   public static void R(String[] var0) {
      D = var0;
   }

   public static String[] m() {
      return D;
   }

   static {
      Loader.initClass(eu.class);
      _73b56713a30cc90887969f6902bcc37b();
   }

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

   private static native void _73b56713a30cc90887969f6902bcc37b();
}
