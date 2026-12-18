package a;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jspecify.annotations.Nullable;

public record jW(CNH oT, CN1 Rt, CND Pp, CNM Ak) {
   private static final Map<CN1, String> z = new ConcurrentHashMap<>();
   private static final Map<CN1, String> D = new ConcurrentHashMap<>();
   private static final Map<CNM, jW> U = Stream.of(new jW(LC.M7, null, null, iY.F), new jW(LC.K, null, null, iY.q), new jW(LC.l, null, null, iY.ri))
      .collect(Collectors.toUnmodifiableMap(jW::Ak, Function.identity()));

   public static jW N(CNH var0) {
      return new jW(var0, null, null, null);
   }

   public static jW[] k(CNH... var0) {
      return Arrays.stream(var0).map(jW::N).toArray(jW[]::new);
   }

   public static jW j(CNH var0, CN1 var1) {
      return new jW(var0, var1, null, null);
   }

   public static jW z(CND var0) {
      return new jW(LC.Mb, null, var0, null);
   }

   public static @Nullable jW C(CNM var0) {
      return U.get(var0);
   }

   public String N() {
      String var1 = String.valueOf(ia.N().J().T(this.oT));
      if (this.Pp != null) {
         return var1 + "|" + this.Pp.O();
      } else if (this.Ak != null) {
         return var1 + "|" + this.Ak.O();
      } else {
         return this.Rt == null ? var1 : var1 + "|" + N(this.Rt);
      }
   }

   Object c() {
      return this.Rt == null && this.Pp == null && this.Ak == null ? ia.N().J().T(this.oT) : this.N();
   }

   public String K() {
      if (this.Pp != null) {
         return ia.N().l().h(this.Pp).U() + " Spawner";
      } else {
         return this.Ak == null ? this.o().J().U() : ia.N().w().F(this.Ak).U();
      }
   }

   public Pg o() {
      return this.Rt == null ? ia.N().J().F(this.oT) : ia.N().J().K(this.oT, this.Rt);
   }

   public boolean x(Pg var1) {
      if (!var1.G(this.oT)) {
         return false;
      } else if (this.Pp != null || this.Ak != null) {
         return false;
      } else {
         return this.Rt == null ? true : h(this.Rt).equals(x(var1.t()));
      }
   }

   private static String h(CN1 var0) {
      return z.computeIfAbsent(var0, var0x -> x(ia.N().J().K(var0x)));
   }

   private static String x(Iterable<rE> var0) {
      return StreamSupport.<rE>stream(var0.spliterator(), false).map(var0x -> var0x.f().O().toString()).distinct().sorted().collect(Collectors.joining("+"));
   }

   private static String N(CN1 var0) {
      return D.computeIfAbsent(var0, jW::s);
   }

   private static String s(CN1 var0) {
      String var1 = h(var0);

      for (CN1 var3 : ia.N().J().E()) {
         if (var1.equals(h(var3))) {
            return var3.O().toString();
         }
      }

      return var0.O().toString();
   }
}
