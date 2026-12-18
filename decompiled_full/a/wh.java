package a;

import java.lang.foreign.MemorySegment;

@FunctionalInterface
public interface wh {
   long z(long var1, MemorySegment var3, MemorySegment var4);

   static wh N(byte[] var0) {
      return new CFm(var0);
   }
}
