package a;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface Lb {
   float w = 32.0F;
   float A = 2.125F;

   void P(_F var1, Pg var2, float var3, float var4, float var5, float var6);

   default void J(_F var1, Pg var2, float var3, float var4, float var5) {
      this.P(var1, var2, var3, var4, var5, 1.0F);
   }

   default void C(_F var1, CNH var2, float var3, float var4, float var5) {
      this.J(var1, ia.N().J().F(var2), var3, var4, var5);
   }

   void j(_F var1, Pg var2, float var3, float var4, float var5, float var6, @Nullable wi var7);

   default void U(_F var1, Pg var2, float var3, float var4, float var5, float var6) {
      this.j(var1, var2, var3, var4, var5, var6, null);
   }

   void Z(_F var1, CEs var2, float var3, float var4, float var5, N8 var6, pD var7);

   void S(_F var1, String var2, float var3, float var4, float var5, N8 var6, pD var7);

   void m(_F var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8);

   boolean E(_F var1, CNH var2, ME var3);

   void S(_F var1, CNH var2);

   boolean U(_F var1, Pg var2, ME var3);

   void c(_F var1, Pg var2);

   boolean S(String var1, ME var2);

   boolean I(ME var1);

   boolean h(CN2 var1, ME var2);

   void M(_F var1, a_ var2, float var3, float var4, float var5, float var6, boolean var7);

   void x(_F var1, CN2 var2, float var3, float var4, float var5, od var6);

   @Nullable CM e(CNH var1);

   void G(jI var1, int var2, int var3, float var4, float var5, List<Mz> var6);

   void Y(_F var1, Bd var2, float var3, float var4, int var5, boolean var6);

   int E(Bd var1);

   int Z(String var1);

   void l(_F var1, float var2, float var3, float var4, N8 var5, pD var6);
}
