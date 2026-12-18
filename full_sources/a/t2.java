package a;

import java.lang.invoke.MethodHandles;
import java.util.List;

public class t2 {
   private static final Qn I = new Qn();
   private final iC g;
   private final b6 u;
   private static final long a = odd.Gq(MethodHandles.lookup().lookupClass());

   t2(iC var1, Kl var2) {
      this.g = new iC(var1);
      this.u = new b6(var2);
   }

   void o(Object[] var1) {
      this.g.U((iC)var1[0]);
   }

   public static mU P() {
      return I.N();
   }

   void R(Object[] var1) {
      long var2 = (Long)var1[0];
      Gz var6 = (Gz)var1[3];
      e_ var4 = (e_)var1[1];
      pD var5 = (pD)var1[2];
      var2 = a ^ var2;
      long var7 = var2 ^ 83276093406420L;
      List var9 = I.h(var4.jB(), VN.p(this.g, var6));
      this.u.U(new Object[]{var7, var9, var4.jB().l(), this.E(new Object[]{var6}), var5});
   }

   void m(Object[] var1) {
      double var7 = (Double)var1[4];
      long var3 = (Long)var1[2];
      Gz var6 = (Gz)var1[3];
      rq var2 = (rq)var1[1];
      e_ var5 = (e_)var1[0];
      var3 = a ^ var3;
      long var9 = var3 ^ 85796634715538L;
      List var11 = I.h(var5.jB(), VN.p(this.g, var6));
      b6 var10000 = this.u;
      Object[] var10008 = new Object[]{null, null, var5.jB().l(), this.E(new Object[]{var6}), var2, var7};
      var10008[1] = var9;
      var10008[0] = var11;
      var10000.x(var10008);
   }

   public void g(e_ var1, Ag var2, Gz var3) {
      long var4 = a ^ 81270555741066L;
      long var6 = var4 ^ 123428880003247L;
      List var8 = I.p(var1.jB(), var2.jo(), VN.p(this.g, var3));
      this.u.U(new Object[]{var6, var8, var1.jB().l(), this.E(new Object[]{var3}), var2.jP()});
   }

   void p(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var4 = (Integer)var1[5];
      e_ var5 = (e_)var1[2];
      int var6 = (Integer)var1[0];
      Gz var7 = (Gz)var1[4];
      long var8 = ((long)var6 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      long var10 = var8 ^ 35598703915288L;
      this.u.B(new Object[]{var10, I.p(var5.jB(), ((Ag)var1[3]).jo(), VN.p(this.g, var7)), var5.jB().l(), this.E(new Object[]{var7})});
   }

   void H(Object[] var1) {
      Gz var4 = (Gz)var1[2];
      long var2 = (Long)var1[0];
      FO var5 = (FO)var1[1];
      var2 = a ^ var2;
      long var6 = var2 ^ 112770680533524L;
      List var8 = I.h(var5, VN.p(this.g, var4));
      this.u.B(new Object[]{var6, var8, var5.l(), this.E(new Object[]{var4})});
   }

   private iC E(Object[] var1) {
      return new iC(this.g).l((Gz)var1[0]);
   }
}
