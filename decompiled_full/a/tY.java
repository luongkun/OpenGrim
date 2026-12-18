package a;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import native.Loader;

public record tY(Set<CEb> gu, int nv, lo n1, int nY, boolean D1, xF b1, Object dw) {
   public static int J;
   public static int x;
   private static long a;

   public tY(Set<CEb> gu, int nv, lo n1, int nY, boolean D1, xF b1, Object dw) {
      gu = gu != null && !gu.isEmpty() ? Collections.unmodifiableSet(EnumSet.copyOf(gu)) : Set.of();
      nv = nv < 0 ? -1 : Math.max(1, nv);
      n1 = n1 == null ? lo.K : n1;
      nY = nY < 0 ? -1 : nY;
      this.gu = gu;
      this.nv = nv;
      this.n1 = n1;
      this.nY = nY;
      this.D1 = D1;
      this.b1 = b1;
      this.dw = dw;
   }

   public static native CFN A(CEb var0, CEb... var1);

   public native boolean k(CEb var1);

   public native boolean DQ();

   public native boolean D();

   public native boolean u();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Set<CEb> gu();

   public native int nv();

   public native lo n1();

   public native int nY();

   public native boolean D1();

   public native xF b1();

   public native Object dw();

   static {
      Loader.initClass(tY.class);
      _242553fbd34f93fd8af85ee450aa6cc2();
   }

   private static native void _242553fbd34f93fd8af85ee450aa6cc2();
}
