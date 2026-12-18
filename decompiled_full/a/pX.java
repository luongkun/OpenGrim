package a;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

public interface pX {
   rq Z();

   @Nullable rq t(n_ var1);

   void S(rq var1, Runnable var2);

   jI A(ef var1, boolean var2);

   jI M(ef var1);

   void h(n_ var1, rq var2, Consumer<So> var3);

   void X(n_ var1, FR var2, Consumer<So> var3);

   default void e(n_ var1, rq var2, Consumer<So> var3) {
      this.K(var1, var2, var2.T(), var2.n(), var3);
   }

   void K(n_ var1, rq var2, int var3, int var4, Consumer<So> var5);

   void v(n_ var1, int var2, Consumer<B7> var3, @Nullable Consumer<So> var4);

   void U(DV var1, n_ var2, int var3, Consumer<B7> var4, @Nullable Consumer<So> var5);

   void b(n_ var1, int var2, Consumer<ByteBuffer> var3, String var4, Consumer<So> var5);

   Oy i(dz var1, int var2, Consumer<ByteBuffer> var3, String var4);

   void c(gv var1, CPq var2, Oy var3, g8 var4, Consumer<So> var5);

   void n(n_ var1, ByteBuffer var2, int var3, int var4, String var5, Consumer<So> var6);

   List<String> F();

   CEq w();

   @Nullable yZ c(String var1);

   yZ E();

   yZ n(String var1);

   yZ y(String var1, int var2, int var3);

   void f(rq var1, rq var2);

   void A(rq var1, Runnable var2);

   boolean O(rq var1, Runnable var2);

   void C(Runnable var1);

   boolean t();

   boolean g();

   double P();

   long M();

   W1 l();
}
