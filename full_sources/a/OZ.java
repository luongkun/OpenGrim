package a;

import java.lang.invoke.MethodHandles;

record OZ(Qe oI, Runnable wQ) implements Runnable {
   private static final long a = odd.tO(MethodHandles.lookup().lookupClass());

   @Override
   public void run() {
      long var1 = a ^ 42361234510989L;
      long var3 = var1 ^ 12351728681440L;
      if (oR.k) {
         Runnable var10002 = this.wQ;
         oR.h(new Object[]{this.oI, var3, var10002});
      } else {
         this.wQ.run();
      }
   }
}
