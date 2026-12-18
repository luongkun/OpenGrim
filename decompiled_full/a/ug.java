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

public class ug extends xC {
   private final bN E;
   private final AQ s;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] j;
   private static String[] k;

   public ug() {
      long var1 = a ^ 19372978653720L;
      super(eu.B(b<"v">(8366, 7312016666050420199L ^ var1), false, zO.P));
      int[] var10004 = new int[b<"v">(12747, 1557191769954667705L ^ var1)];
      var10004[0] = b<"v">(7239, 4914029374899446017L ^ var1);
      var10004[1] = b<"v">(31592, 5239734325831665196L ^ var1);
      var10004[2] = b<"v">(31592, 5239734325831665196L ^ var1);
      var10004[3] = b<"v">(5776, 3871179879279324135L ^ var1);
      var10004[4] = b<"v">(2621, 7772255335203731291L ^ var1);
      var10004[5] = b<"v">(1648, 6003619858511330079L ^ var1);
      var10004[b<"v">(22619, 2014242355007431993L ^ var1)] = b<"v">(31413, 3199904939318314994L ^ var1);
      var10004[b<"v">(2758, 769815686409648007L ^ var1)] = b<"v">(31592, 5239734325831665196L ^ var1);
      var10004[b<"v">(7425, 6499634618065969275L ^ var1)] = b<"v">(31592, 5239734325831665196L ^ var1);
      var10004[b<"v">(19407, 917399636718499490L ^ var1)] = b<"v">(15227, 7709330901596227102L ^ var1);
      var10004[b<"v">(15229, 6425422201390450239L ^ var1)] = b<"v">(16986, 1362668822900522804L ^ var1);
      var10004[b<"v">(28104, 4569399924119081142L ^ var1)] = b<"v">(31592, 5239734325831665196L ^ var1);
      var10004[b<"v">(30636, 1181488443055082199L ^ var1)] = b<"v">(32343, 646321514042917684L ^ var1);
      var10004[b<"v">(5963, 8461756917209950723L ^ var1)] = b<"v">(30197, 507899585431636116L ^ var1);
      this.E = c<"u">(
         c<"u">(
            c<"u">(
               c<"u">(c<"u">(new bN(this, c<"ë">(var10004, 1551387106390120537L, var1)), 1.0, 1549309978732045472L, var1), 0.0, 1549451877448956493L, var1),
               20.0,
               1550088624274079136L,
               var1
            ),
            10.0,
            1550649464002935980L,
            var1
         ),
         a<"u">(16492, 9033633862967546756L ^ var1),
         1551233230220353802L,
         var1
      );
      var10004 = new int[b<"v">(14968, 5081693892174464821L ^ var1)];
      var10004[0] = b<"v">(1449, 9073369763760208106L ^ var1);
      var10004[1] = b<"v">(15227, 7709330901596227102L ^ var1);
      var10004[2] = b<"v">(15227, 7709330901596227102L ^ var1);
      var10004[3] = b<"v">(31592, 5239734325831665196L ^ var1);
      var10004[4] = b<"v">(32343, 646321514042917684L ^ var1);
      var10004[5] = b<"v">(1648, 6003619858511330079L ^ var1);
      var10004[b<"v">(22619, 2014242355007431993L ^ var1)] = b<"v">(5148, 6852119584955066729L ^ var1);
      var10004[b<"v">(2758, 769815686409648007L ^ var1)] = b<"v">(30694, 5691980370855889566L ^ var1);
      var10004[b<"v">(7425, 6499634618065969275L ^ var1)] = b<"v">(2621, 7772255335203731291L ^ var1);
      var10004[b<"v">(19407, 917399636718499490L ^ var1)] = b<"v">(5776, 3871179879279324135L ^ var1);
      var10004[b<"v">(15229, 6425422201390450239L ^ var1)] = b<"v">(7958, 6153236309804671591L ^ var1);
      var10004[b<"v">(28104, 4569399924119081142L ^ var1)] = b<"v">(16986, 1362668822900522804L ^ var1);
      var10004[b<"v">(30636, 1181488443055082199L ^ var1)] = b<"v">(29890, 2819051328235538825L ^ var1);
      var10004[b<"v">(5963, 8461756917209950723L ^ var1)] = b<"v">(1648, 6003619858511330079L ^ var1);
      var10004[b<"v">(12747, 1557191769954667705L ^ var1)] = b<"v">(20834, 6530898590300974091L ^ var1);
      var10004[b<"v">(1835, 8963664361736436299L ^ var1)] = b<"v">(29808, 575538413441321229L ^ var1);
      var10004[b<"v">(9430, 6909842110217116094L ^ var1)] = b<"v">(2621, 7772255335203731291L ^ var1);
      var10004[b<"v">(17617, 2861272830376491423L ^ var1)] = b<"v">(29890, 2819051328235538825L ^ var1);
      var10004[b<"v">(10115, 6580408915278584565L ^ var1)] = b<"v">(23269, 1351002088038246319L ^ var1);
      var10004[b<"v">(9132, 9140713167851904739L ^ var1)] = b<"v">(1648, 6003619858511330079L ^ var1);
      var10004[b<"v">(16728, 7904603557038832680L ^ var1)] = b<"v">(5148, 6852119584955066729L ^ var1);
      var10004[b<"v">(21262, 1533424440716570218L ^ var1)] = b<"v">(23269, 1351002088038246319L ^ var1);
      var10004[b<"v">(19415, 1581982195840104091L ^ var1)] = b<"v">(1648, 6003619858511330079L ^ var1);
      var10004[b<"v">(16974, 6534113205730393911L ^ var1)] = b<"v">(16809, 4502302507096095962L ^ var1);
      var10004[b<"v">(4676, 8384964728869515054L ^ var1)] = b<"v">(29808, 575538413441321229L ^ var1);
      var10004[b<"v">(25210, 5785509108149427973L ^ var1)] = b<"v">(7958, 6153236309804671591L ^ var1);
      var10004[b<"v">(5188, 1318895562622134575L ^ var1)] = b<"v">(30197, 507899585431636116L ^ var1);
      this.s = (AQ)c<"u">(new AQ(this, c<"ë">(var10004, 1551387106390120537L, var1)), false, 1551318818005656151L, var1);
   }

   @EventHandler
   public native void m(YK var1);

   @Generated
   public native bN A();

   @Generated
   public native AQ c();

   static {
      Loader.initClass(ug.class);
      _d06bfe318f390a195d18d84088a53feb();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _d06bfe318f390a195d18d84088a53feb();
}
