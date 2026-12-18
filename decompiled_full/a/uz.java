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

public class uz extends xC {
   private final bZ F;
   private final ri Z;
   private final ri L;
   private final bA b;
   private final bZ z;
   private final ri U;
   private final ri u;
   private final ri j;
   private int D;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public uz() {
      long var1 = a ^ 131059683090346L;
      super(eu.B(a<"i">(25297, 7998695721817533683L ^ var1), false, zO.z));
      this.F = new bZ(
         this,
         b<"ä">(
            new int[]{
               a<"i">(18729, 3327699151237203718L ^ var1),
               a<"i">(21555, 6521634610379643399L ^ var1),
               a<"i">(29123, 5775521470697635781L ^ var1),
               a<"i">(28774, 1989073476959993413L ^ var1)
            },
            -6319005007264185822L,
            var1
         )
      );
      bZ var10003 = this.F;
      int[] var10004 = new int[a<"i">(26958, 4486929067617675126L ^ var1)];
      var10004[0] = a<"i">(21376, 4140804632506129792L ^ var1);
      var10004[1] = a<"i">(24649, 7340125101248736832L ^ var1);
      var10004[2] = a<"i">(28335, 2476867786152468642L ^ var1);
      var10004[3] = a<"i">(28854, 8137653565378690714L ^ var1);
      var10004[4] = a<"i">(4110, 5220053173598527024L ^ var1);
      var10004[5] = a<"i">(24649, 7340125101248736832L ^ var1);
      var10004[a<"i">(4610, 41554728508398592L ^ var1)] = a<"i">(28854, 8137653565378690714L ^ var1);
      this.Z = new ri(var10003, b<"ä">(var10004, -6319005007264185822L, var1));
      this.L = new ri(
         this.F,
         b<"ä">(
            new int[]{
               a<"i">(12311, 5165245309656415802L ^ var1),
               a<"i">(28774, 1989073476959993413L ^ var1),
               a<"i">(29015, 2159696761405702000L ^ var1),
               a<"i">(7696, 6912967459336851515L ^ var1),
               a<"i">(28854, 8137653565378690714L ^ var1)
            },
            -6319005007264185822L,
            var1
         )
      );
      var10004 = new int[a<"i">(22869, 7409704797581563730L ^ var1)];
      var10004[0] = a<"i">(6280, 8142557740014868109L ^ var1);
      var10004[1] = a<"i">(1747, 7112509806660094180L ^ var1);
      var10004[2] = a<"i">(1747, 7112509806660094180L ^ var1);
      var10004[3] = a<"i">(21555, 6521634610379643399L ^ var1);
      var10004[4] = a<"i">(13879, 2161330559858030599L ^ var1);
      var10004[5] = a<"i">(28774, 1989073476959993413L ^ var1);
      var10004[a<"i">(4610, 41554728508398592L ^ var1)] = a<"i">(29123, 5775521470697635781L ^ var1);
      var10004[a<"i">(26958, 4486929067617675126L ^ var1)] = a<"i">(21014, 6194476523297233931L ^ var1);
      var10004[a<"i">(14101, 6632817809008965913L ^ var1)] = a<"i">(21376, 4140804632506129792L ^ var1);
      var10004[a<"i">(24722, 1565573907544207019L ^ var1)] = a<"i">(28854, 8137653565378690714L ^ var1);
      var10004[a<"i">(19417, 1386102819668313554L ^ var1)] = a<"i">(28774, 1989073476959993413L ^ var1);
      var10004[a<"i">(27607, 4562823718730524158L ^ var1)] = a<"i">(31408, 5581294651640640662L ^ var1);
      var10004[a<"i">(30293, 1729464929974876260L ^ var1)] = a<"i">(28335, 2476867786152468642L ^ var1);
      this.b = b<"F">(
         b<"F">(new bA(this, b<"ä">(var10004, -6319005007264185822L, var1)), CFi.Z, -6318920937293904331L, var1),
         new CNc[]{b<"á">(-6316943231675960079L, var1)},
         -6319400868298493529L,
         var1
      );
      var10004 = new int[a<"i">(13322, 8396287713427241520L ^ var1)];
      var10004[0] = a<"i">(29744, 3317282375665351217L ^ var1);
      var10004[1] = a<"i">(1747, 7112509806660094180L ^ var1);
      var10004[2] = a<"i">(21555, 6521634610379643399L ^ var1);
      var10004[3] = a<"i">(31426, 432025710338241729L ^ var1);
      var10004[4] = a<"i">(11841, 1480580288893132916L ^ var1);
      var10004[5] = a<"i">(21014, 6194476523297233931L ^ var1);
      var10004[a<"i">(4610, 41554728508398592L ^ var1)] = a<"i">(32257, 723378494053380146L ^ var1);
      var10004[a<"i">(26958, 4486929067617675126L ^ var1)] = a<"i">(21555, 6521634610379643399L ^ var1);
      var10004[a<"i">(14101, 6632817809008965913L ^ var1)] = a<"i">(21014, 6194476523297233931L ^ var1);
      var10004[a<"i">(24722, 1565573907544207019L ^ var1)] = a<"i">(11890, 4181333268746510428L ^ var1);
      var10004[a<"i">(19417, 1386102819668313554L ^ var1)] = a<"i">(28774, 1989073476959993413L ^ var1);
      var10004[a<"i">(27607, 4562823718730524158L ^ var1)] = a<"i">(25297, 7998695721817533683L ^ var1);
      var10004[a<"i">(30293, 1729464929974876260L ^ var1)] = a<"i">(1747, 7112509806660094180L ^ var1);
      var10004[a<"i">(22869, 7409704797581563730L ^ var1)] = a<"i">(4110, 5220053173598527024L ^ var1);
      var10004[a<"i">(29284, 4500895222727736384L ^ var1)] = a<"i">(31426, 432025710338241729L ^ var1);
      var10004[a<"i">(309, 1807187336500416264L ^ var1)] = a<"i">(28774, 1989073476959993413L ^ var1);
      this.z = new bZ(this, b<"ä">(var10004, -6319005007264185822L, var1));
      var10003 = this.z;
      var10004 = new int[a<"i">(4610, 41554728508398592L ^ var1)];
      var10004[0] = a<"i">(14111, 494543652846713143L ^ var1);
      var10004[1] = a<"i">(21555, 6521634610379643399L ^ var1);
      var10004[2] = a<"i">(20808, 3868635525293498221L ^ var1);
      var10004[3] = a<"i">(13879, 2161330559858030599L ^ var1);
      var10004[4] = a<"i">(28774, 1989073476959993413L ^ var1);
      var10004[5] = a<"i">(20808, 3868635525293498221L ^ var1);
      this.U = new ri(var10003, b<"ä">(var10004, -6319005007264185822L, var1));
      var10003 = this.z;
      var10004 = new int[a<"i">(14101, 6632817809008965913L ^ var1)];
      var10004[0] = a<"i">(18111, 1804764474200967333L ^ var1);
      var10004[1] = a<"i">(20808, 3868635525293498221L ^ var1);
      var10004[2] = a<"i">(28335, 2476867786152468642L ^ var1);
      var10004[3] = a<"i">(7696, 6912967459336851515L ^ var1);
      var10004[4] = a<"i">(29123, 5775521470697635781L ^ var1);
      var10004[5] = a<"i">(7696, 6912967459336851515L ^ var1);
      var10004[a<"i">(4610, 41554728508398592L ^ var1)] = a<"i">(4110, 5220053173598527024L ^ var1);
      var10004[a<"i">(26958, 4486929067617675126L ^ var1)] = a<"i">(24649, 7340125101248736832L ^ var1);
      this.u = new ri(var10003, b<"ä">(var10004, -6319005007264185822L, var1));
      var10003 = this.z;
      var10004 = new int[a<"i">(19417, 1386102819668313554L ^ var1)];
      var10004[0] = a<"i">(7576, 7870569832282002360L ^ var1);
      var10004[1] = a<"i">(28774, 1989073476959993413L ^ var1);
      var10004[2] = a<"i">(1747, 7112509806660094180L ^ var1);
      var10004[3] = a<"i">(29123, 5775521470697635781L ^ var1);
      var10004[4] = a<"i">(21014, 6194476523297233931L ^ var1);
      var10004[5] = a<"i">(29744, 3317282375665351217L ^ var1);
      var10004[a<"i">(4610, 41554728508398592L ^ var1)] = a<"i">(1747, 7112509806660094180L ^ var1);
      var10004[a<"i">(26958, 4486929067617675126L ^ var1)] = a<"i">(21555, 6521634610379643399L ^ var1);
      var10004[a<"i">(14101, 6632817809008965913L ^ var1)] = a<"i">(31426, 432025710338241729L ^ var1);
      var10004[a<"i">(24722, 1565573907544207019L ^ var1)] = a<"i">(11841, 1480580288893132916L ^ var1);
      this.j = new ri(var10003, b<"ä">(var10004, -6319005007264185822L, var1));
      this.D = a<"i">(24582, 3972892576524791325L ^ var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void E(Yy var1);

   @EventHandler
   public native void Z(Y5 var1);

   private native int d(Object[] var1);

   static {
      Loader.initClass(uz.class);
      _69ac12eb9dceecea934937a075e58e68();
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

   private static native void _69ac12eb9dceecea934937a075e58e68();
}
