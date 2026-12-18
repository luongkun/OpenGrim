package a;

import java.lang.invoke.MethodHandles;
import org.jspecify.annotations.Nullable;

class mD implements DN {
   private final mS V;
   private static final long a = odd.ap(MethodHandles.lookup().lookupClass());

   mD(long var1) {
      var1 = a ^ var1;
      long var10001 = var1 ^ 7607361972371L;
      int var3 = (int)((var1 ^ 7607361972371L) >>> 32);
      int var4 = (int)((var1 ^ 7607361972371L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      super();
      this.V = new mS(var3, (short)var4, (char)var5);
   }

   @Override
   public boolean B() {
      return C0l.F();
   }

   @Override
   public boolean R() {
      long var1 = a ^ 16807763291598L;
      long var3 = var1 ^ 74451307910347L;
      return this.V.C(new Object[]{var3});
   }

   @Override
   public boolean G() {
      return C0l.X();
   }

   @Override
   public void x(boolean var1) {
      C0l.U(var1);
   }

   @Override
   public boolean H() {
      return C0l.o();
   }

   @Override
   public void A() {
      C0l.i();
   }

   @Override
   public boolean n() {
      return C0l.x();
   }

   @Override
   public rq S() {
      return La.R(C0l.w());
   }

   @Override
   public @Nullable rq Y() {
      return La.R(C0l.g());
   }

   @Override
   public @Nullable rq f() {
      return La.R(C0l.J());
   }

   @Override
   public @Nullable rq w() {
      return La.R(C0l.l());
   }

   @Override
   public @Nullable rq X() {
      return La.R(C0l.T());
   }

   @Override
   public @Nullable rq l() {
      return La.R(C0l.O());
   }

   @Override
   public @Nullable rq v() {
      return La.R(C0l.y());
   }
}
