package a;

import java.util.List;
import lombok.Generated;

public class CJ0<T> {
   private final int[] q;
   private final String E;
   private final T D;
   private final bJ n;
   private final boolean F;
   private final D0 g;
   private boolean i;

   CJ0(N9 var1, T var2, boolean var3, bJ var4) {
      this.q = var1.k();
      this.E = var1.toString();
      this.D = (T)var2;
      this.i = var3;
      this.n = var4;
      this.F = var3;
      this.g = var4.f();
   }

   public boolean a() {
      return this.i;
   }

   public D0 Y() {
      return this.n.f();
   }

   public List<AY> j() {
      return List.of(this.n);
   }

   void F(Object[] var1) {
      this.i = (Boolean)var1[0];
   }

   void h(Object[] var1) {
      double var4 = (Double)var1[1];
      double var2 = (Double)var1[0];
      this.n.h(Math.min(var2, var4), Math.max(var2, var4));
   }

   void i(Object[] var1) {
      this.F(new Object[]{this.F});
      Object[] var10004 = new Object[]{null, this.g.q2()};
      var10004[0] = this.g.qv();
      this.h(var10004);
   }

   @Generated
   public int[] n() {
      return this.q;
   }

   @Generated
   public String a() {
      return this.E;
   }

   @Generated
   public T s() {
      return this.D;
   }
}
