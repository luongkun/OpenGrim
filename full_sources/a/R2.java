package a;

import native.Loader;

public class R2 {
   final CP0 b;
   final NO O;
   final long i;
   o9 h;
   int y;
   int B;
   long X;
   long W;
   long v;
   private static long a;
   private static long c;
   private static long d;

   R2(CP0 var1, int var2, NO var3, long var4, char var6, char var7) {
      long var8 = ((long)var2 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48) ^ a;
      super();
      this.B = (int)c;
      this.X = d;
      this.b = var1;
      this.O = var3;
      this.i = var4;
   }

   static {
      Loader.initClass(R2.class);
      _d73576525cdf1f83cfc17301c7f3fc60();
   }

   private static native void _d73576525cdf1f83cfc17301c7f3fc60();
}
