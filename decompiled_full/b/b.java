package b;

public class b {
   private final boolean cancellable;
   private boolean cancelled;
   private Object returnValue;
   private boolean returnValueSet;

   public b(boolean var1) {
      this.cancellable = var1;
   }

   public b(boolean var1, Object var2) {
      this.cancellable = var1;
      this.returnValue = var2;
      this.returnValueSet = true;
   }

   public boolean f() {
      return this.cancellable;
   }

   public boolean a() {
      return this.cancelled;
   }

   public void c(boolean var1) {
      if (var1 && !this.cancellable) {
         throw new IllegalArgumentException("Cannot cancel a non-cancellable callback");
      }

      this.cancelled = var1;
   }

   public Object b() {
      if (!this.returnValueSet) {
         throw new IllegalStateException("Return value not set");
      } else {
         return this.returnValue;
      }
   }

   public <T> T g() {
      return (T)this.b();
   }

   public void d(Object var1) {
      this.c(true);
      this.returnValue = var1;
      this.returnValueSet = true;
   }

   public void e() {
      this.c(true);
   }

   public boolean h() {
      return (Boolean)this.b();
   }

   public byte i() {
      return (Byte)this.b();
   }

   public char j() {
      return (Character)this.b();
   }

   public short k() {
      return (Short)this.b();
   }

   public int l() {
      return (Integer)this.b();
   }

   public long m() {
      return (Long)this.b();
   }

   public float n() {
      return (Float)this.b();
   }

   public double o() {
      return (Double)this.b();
   }
}
