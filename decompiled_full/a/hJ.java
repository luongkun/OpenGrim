package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class hJ extends xC implements F5 {
   private final bJ s;
   private final bJ c;
   private final bJ v;
   private final bN h;
   private final AQ Z;
   private final bN u;
   private final bN g;
   private final bN N;
   private final bZ D;
   private final ri R;
   private final ri k;
   private final AQ o;
   private final bJ O;
   private final PW M;
   private final aZ V;
   private final aZ X;
   private final aZ L;
   private nI l;
   private CEs z;
   private mz f;
   private mz G;
   private int q;
   private int w;
   private boolean j;
   private final dp A;
   private static long a;
   private static String[] b;
   private static ConcurrentMap d;
   private static Map n;
   private static long[] p;
   private static ConcurrentMap r;
   private static Map E;
   private static Object[] F;
   private static String[] I;

   public hJ() {
      long var1 = a ^ 19320002733996L;
      super(eu.B(b<"v">(28026, 7457036742239265474L ^ var1), false, zO.c).A(false));
      int[] var10004 = new int[b<"v">(3686, 6281629464104124897L ^ var1)];
      var10004[0] = b<"v">(28792, 2080081044837023714L ^ var1);
      var10004[1] = b<"v">(19815, 4577004539999552250L ^ var1);
      var10004[2] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[3] = b<"v">(26026, 8358801283744377396L ^ var1);
      var10004[4] = b<"v">(28792, 2080081044837023714L ^ var1);
      var10004[5] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(22096, 1923239659229223369L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(23713, 9109308038290936627L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(19815, 4577004539999552250L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(32305, 2175625022112870786L ^ var1);
      var10004[b<"v">(26637, 2827012660756621184L ^ var1)] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[b<"v">(3225, 7115412256693109517L ^ var1)] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[b<"v">(28525, 2562777609411010785L ^ var1)] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[b<"v">(17470, 6511908825177295797L ^ var1)] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[b<"v">(25348, 6176178011527130264L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      this.s = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bJ(this, c<"ï">(var10004, -7032698544345218049L, var1)), 0.1, -7030393777756823857L, var1), 0.0, -7031907624628039223L, var1),
               10.0,
               -7033975761336876339L,
               var1
            ),
            2.0,
            3.5,
            -7030871085718360352L,
            var1
         ),
         a<"e">(17253, 6283818544667289687L ^ var1),
         -7031733832039959212L,
         var1
      );
      var10004 = new int[b<"v">(26170, 9072071981162441121L ^ var1)];
      var10004[0] = b<"v">(27055, 6247951997433095698L ^ var1);
      var10004[1] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[2] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[3] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[4] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[5] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(5414, 1699324068567079583L ^ var1);
      this.c = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bJ(this, c<"ï">(var10004, -7032698544345218049L, var1)), 10.0, -7030393777756823857L, var1), 0.0, -7031907624628039223L, var1),
               2500.0,
               -7033975761336876339L,
               var1
            ),
            100.0,
            500.0,
            -7030871085718360352L,
            var1
         ),
         a<"e">(12569, 8102244743633410601L ^ var1),
         -7031733832039959212L,
         var1
      );
      var10004 = new int[b<"v">(26637, 2827012660756621184L ^ var1)];
      var10004[0] = b<"v">(24877, 8091489160995581605L ^ var1);
      var10004[1] = b<"v">(7938, 466923477773373591L ^ var1);
      var10004[2] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[3] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[4] = b<"v">(15258, 8741013797648495654L ^ var1);
      var10004[5] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(23713, 9109308038290936627L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(22423, 3087422006743177245L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(5414, 1699324068567079583L ^ var1);
      this.v = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bJ(this, c<"ï">(var10004, -7032698544345218049L, var1)), 10.0, -7030393777756823857L, var1), 0.0, -7031907624628039223L, var1),
               2000.0,
               -7033975761336876339L,
               var1
            ),
            500.0,
            500.0,
            -7030871085718360352L,
            var1
         ),
         a<"e">(12569, 8102244743633410601L ^ var1),
         -7031733832039959212L,
         var1
      );
      var10004 = new int[b<"v">(26511, 5917911328996435984L ^ var1)];
      var10004[0] = b<"v">(17086, 5216119247793327418L ^ var1);
      var10004[1] = b<"v">(13232, 6571563623297088574L ^ var1);
      var10004[2] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[3] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[4] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[5] = b<"v">(4115, 1537636497454423954L ^ var1);
      this.h = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bN(this, c<"ï">(var10004, -7032698544345218049L, var1)), 1.0, -7033870874474128767L, var1), 1.0, -7034512142086929844L, var1),
               100.0,
               -7033601319318366786L,
               var1
            ),
            100.0,
            -7031979462163380147L,
            var1
         ),
         a<"e">(31679, 1765491057699836044L ^ var1),
         -7031196994619342267L,
         var1
      );
      var10004 = new int[b<"v">(23189, 7540416763892372793L ^ var1)];
      var10004[0] = b<"v">(10227, 4760087249910655077L ^ var1);
      var10004[1] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[2] = b<"v">(10294, 2570264399243863936L ^ var1);
      var10004[3] = b<"v">(32305, 2175625022112870786L ^ var1);
      var10004[4] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[5] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(17146, 423033725808708928L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(13693, 4211161798890617542L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(10294, 2570264399243863936L ^ var1);
      var10004[b<"v">(26637, 2827012660756621184L ^ var1)] = b<"v">(7938, 466923477773373591L ^ var1);
      var10004[b<"v">(3225, 7115412256693109517L ^ var1)] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[b<"v">(28525, 2562777609411010785L ^ var1)] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(17470, 6511908825177295797L ^ var1)] = b<"v">(24877, 8091489160995581605L ^ var1);
      var10004[b<"v">(25348, 6176178011527130264L ^ var1)] = b<"v">(19815, 4577004539999552250L ^ var1);
      var10004[b<"v">(3686, 6281629464104124897L ^ var1)] = b<"v">(16501, 8632041353442791405L ^ var1);
      var10004[b<"v">(18195, 6551815056817588385L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      this.Z = (AQ)c<"Ô">(new AQ(this, c<"ï">(var10004, -7032698544345218049L, var1)), true, -7031172785059371282L, var1);
      var10004 = new int[b<"v">(28026, 7457036742239265474L ^ var1)];
      var10004[0] = b<"v">(13693, 4211161798890617542L ^ var1);
      var10004[1] = b<"v">(10294, 2570264399243863936L ^ var1);
      var10004[2] = b<"v">(7938, 466923477773373591L ^ var1);
      var10004[3] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[4] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[5] = b<"v">(24877, 8091489160995581605L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(19815, 4577004539999552250L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(16501, 8632041353442791405L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      this.u = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bN(this, c<"ï">(var10004, -7032698544345218049L, var1)), 1.0, -7033870874474128767L, var1), 0.0, -7034512142086929844L, var1),
               10.0,
               -7033601319318366786L,
               var1
            ),
            3.0,
            -7031979462163380147L,
            var1
         ),
         a<"e">(25832, 6484657943675981785L ^ var1),
         -7031196994619342267L,
         var1
      );
      var10004 = new int[b<"v">(3686, 6281629464104124897L ^ var1)];
      var10004[0] = b<"v">(27055, 6247951997433095698L ^ var1);
      var10004[1] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[2] = b<"v">(32305, 2175625022112870786L ^ var1);
      var10004[3] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[4] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[5] = b<"v">(22203, 4906968965888579897L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(15258, 8741013797648495654L ^ var1);
      var10004[b<"v">(26637, 2827012660756621184L ^ var1)] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(3225, 7115412256693109517L ^ var1)] = b<"v">(24877, 8091489160995581605L ^ var1);
      var10004[b<"v">(28525, 2562777609411010785L ^ var1)] = b<"v">(19815, 4577004539999552250L ^ var1);
      var10004[b<"v">(17470, 6511908825177295797L ^ var1)] = b<"v">(16501, 8632041353442791405L ^ var1);
      var10004[b<"v">(25348, 6176178011527130264L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      this.g = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bN(this, c<"ï">(var10004, -7032698544345218049L, var1)), 10.0, -7033870874474128767L, var1), 0.0, -7034512142086929844L, var1),
               5000.0,
               -7033601319318366786L,
               var1
            ),
            1000.0,
            -7031979462163380147L,
            var1
         ),
         a<"e">(12569, 8102244743633410601L ^ var1),
         -7031196994619342267L,
         var1
      );
      var10004 = new int[b<"v">(3225, 7115412256693109517L ^ var1)];
      var10004[0] = b<"v">(24877, 8091489160995581605L ^ var1);
      var10004[1] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[2] = b<"v">(7938, 466923477773373591L ^ var1);
      var10004[3] = b<"v">(14490, 6778271415802754825L ^ var1);
      var10004[4] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[5] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(23713, 9109308038290936627L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(22423, 3087422006743177245L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[b<"v">(26637, 2827012660756621184L ^ var1)] = b<"v">(5414, 1699324068567079583L ^ var1);
      this.N = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bN(this, c<"ï">(var10004, -7032698544345218049L, var1)), 10.0, -7033870874474128767L, var1), 0.0, -7034512142086929844L, var1),
               2000.0,
               -7033601319318366786L,
               var1
            ),
            150.0,
            -7031979462163380147L,
            var1
         ),
         a<"e">(12569, 8102244743633410601L ^ var1),
         -7031196994619342267L,
         var1
      );
      var10004 = new int[b<"v">(26637, 2827012660756621184L ^ var1)];
      var10004[0] = b<"v">(24877, 8091489160995581605L ^ var1);
      var10004[1] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[2] = b<"v">(7938, 466923477773373591L ^ var1);
      var10004[3] = b<"v">(14490, 6778271415802754825L ^ var1);
      var10004[4] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[5] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(28792, 2080081044837023714L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(13652, 1727086454973168362L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(26368, 7121570688072460469L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      this.D = new bZ(this, c<"ï">(var10004, -7032698544345218049L, var1));
      this.R = new ri(
         this.D,
         c<"ï">(
            new int[]{b<"v">(13693, 4211161798890617542L ^ var1), b<"v">(19815, 4577004539999552250L ^ var1), b<"v">(11170, 5866328062978974770L ^ var1)},
            -7032698544345218049L,
            var1
         )
      );
      bZ var10003 = this.D;
      var10004 = new int[b<"v">(2710, 4415695352267851015L ^ var1)];
      var10004[0] = b<"v">(23713, 9109308038290936627L ^ var1);
      var10004[1] = b<"v">(19815, 4577004539999552250L ^ var1);
      var10004[2] = b<"v">(32305, 2175625022112870786L ^ var1);
      var10004[3] = b<"v">(11170, 5866328062978974770L ^ var1);
      var10004[4] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[5] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      this.k = new ri(var10003, c<"ï">(var10004, -7032698544345218049L, var1));
      var10004 = new int[b<"v">(25348, 6176178011527130264L ^ var1)];
      var10004[0] = b<"v">(23713, 9109308038290936627L ^ var1);
      var10004[1] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[2] = b<"v">(22423, 3087422006743177245L ^ var1);
      var10004[3] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[4] = b<"v">(5414, 1699324068567079583L ^ var1);
      var10004[5] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(8913, 5153091848886644065L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(13652, 1727086454973168362L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(15258, 8741013797648495654L ^ var1);
      var10004[b<"v">(26637, 2827012660756621184L ^ var1)] = b<"v">(27085, 7987126589457704526L ^ var1);
      var10004[b<"v">(3225, 7115412256693109517L ^ var1)] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[b<"v">(28525, 2562777609411010785L ^ var1)] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[b<"v">(17470, 6511908825177295797L ^ var1)] = b<"v">(15258, 8741013797648495654L ^ var1);
      this.o = (AQ)c<"Ô">(new AQ(this, c<"ï">(var10004, -7032698544345218049L, var1)), false, -7031172785059371282L, var1);
      var10004 = new int[b<"v">(26637, 2827012660756621184L ^ var1)];
      var10004[0] = b<"v">(8913, 5153091848886644065L ^ var1);
      var10004[1] = b<"v">(27592, 1648077610855703676L ^ var1);
      var10004[2] = b<"v">(13652, 1727086454973168362L ^ var1);
      var10004[3] = b<"v">(25933, 4230523494015478472L ^ var1);
      var10004[4] = b<"v">(15258, 8741013797648495654L ^ var1);
      var10004[5] = b<"v">(21776, 2130640210478635655L ^ var1);
      var10004[b<"v">(26511, 5917911328996435984L ^ var1)] = b<"v">(23713, 9109308038290936627L ^ var1);
      var10004[b<"v">(26170, 9072071981162441121L ^ var1)] = b<"v">(4115, 1537636497454423954L ^ var1);
      var10004[b<"v">(2710, 4415695352267851015L ^ var1)] = b<"v">(22423, 3087422006743177245L ^ var1);
      var10004[b<"v">(28026, 7457036742239265474L ^ var1)] = b<"v">(3881, 754184948058013848L ^ var1);
      var10004[b<"v">(15695, 5696028407154635471L ^ var1)] = b<"v">(5414, 1699324068567079583L ^ var1);
      this.O = c<"Ô">(
         c<"Ô">(
            c<"Ô">(
               c<"Ô">(c<"Ô">(new bJ(this, c<"ï">(var10004, -7032698544345218049L, var1)), 25.0, -7030393777756823857L, var1), 0.0, -7031907624628039223L, var1),
               9000.0,
               -7033975761336876339L,
               var1
            ),
            2500.0,
            2500.0,
            -7030871085718360352L,
            var1
         ),
         a<"e">(12569, 8102244743633410601L ^ var1),
         -7031733832039959212L,
         var1
      );
      this.M = new PW(this, c<"Ë">(-7030992741050280445L, var1), false);
      this.V = c<"ï">(-7030451882134800658L, var1);
      this.X = c<"ï">(-7030451882134800658L, var1);
      this.L = c<"ï">(-7030451882134800658L, var1);
      this.q = b<"v">(26368, 7121570688072460469L ^ var1);
      this.A = new dp();
      c<"Ô">(this.u, this.Z::f, -7027338003030818011L, var1);
      c<"Ô">(this.O, this.o::f, -7032120337580662249L, var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void b(Yr var1);

   @EventHandler
   public void x(Yo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hJ.a J
      // 003: ldc2_w 51802756099319
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 45705420910258
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 36645311402155
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 29115358465431
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 86152497881324
      // 022: lxor
      // 023: lstore 10
      // 025: dup2
      // 026: ldc2_w 60735171976394
      // 029: lxor
      // 02a: lstore 12
      // 02c: dup2
      // 02d: ldc2_w 93845750198951
      // 030: lxor
      // 031: lstore 14
      // 033: pop2
      // 034: ldc2_w -3080628758946274898
      // 037: lload 2
      // 038: invokedynamic ï (JJ)I bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: istore 16
      // 03f: aload 0
      // 040: iload 16
      // 042: ifeq 06a
      // 045: ldc2_w -3081189966214538622
      // 048: lload 2
      // 049: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ifne 069
      // 051: goto 05e
      // 054: ldc2_w -3082111174736041227
      // 057: lload 2
      // 058: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: return
      // 05f: ldc2_w -3082111174736041227
      // 062: lload 2
      // 063: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 0
      // 06a: iload 16
      // 06c: ifeq 0a7
      // 06f: lload 8
      // 071: bipush 1
      // 072: anewarray 427
      // 075: dup_x2
      // 076: dup_x2
      // 077: pop
      // 078: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07b: bipush 0
      // 07c: swap
      // 07d: aastore
      // 07e: invokevirtual a/hJ.u ([Ljava/lang/Object;)V
      // 081: aload 1
      // 082: ldc2_w -3084751650101175934
      // 085: lload 2
      // 086: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ifeq 0a6
      // 08e: goto 09b
      // 091: ldc2_w -3082111174736041227
      // 094: lload 2
      // 095: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: return
      // 09c: ldc2_w -3082111174736041227
      // 09f: lload 2
      // 0a0: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: iload 16
      // 0a9: ifeq 0d0
      // 0ac: getfield a/hJ.l La/nI;
      // 0af: invokevirtual a/nI.i ()Z
      // 0b2: ifeq 0f0
      // 0b5: goto 0c2
      // 0b8: ldc2_w -3082111174736041227
      // 0bb: lload 2
      // 0bc: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: goto 0d0
      // 0c6: ldc2_w -3082111174736041227
      // 0c9: lload 2
      // 0ca: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: lload 10
      // 0d2: bipush 1
      // 0d3: anewarray 427
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: invokevirtual a/hJ.Z ([Ljava/lang/Object;)Z
      // 0e2: ifne 0f0
      // 0e5: return
      // 0e6: ldc2_w -3082111174736041227
      // 0e9: lload 2
      // 0ea: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 1
      // 0f1: ldc2_w -3083986047572929583
      // 0f4: lload 2
      // 0f5: invokedynamic Ô (Ljava/lang/Object;JJ)La/Di; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: astore 17
      // 0fc: aload 17
      // 0fe: iload 16
      // 100: ifeq 125
      // 103: instanceof a/W4
      // 106: ifne 217
      // 109: goto 116
      // 10c: ldc2_w -3082111174736041227
      // 10f: lload 2
      // 110: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 17
      // 118: goto 125
      // 11b: ldc2_w -3082111174736041227
      // 11e: lload 2
      // 11f: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: iload 16
      // 127: ifeq 14c
      // 12a: instanceof a/MX
      // 12d: ifne 217
      // 130: goto 13d
      // 133: ldc2_w -3082111174736041227
      // 136: lload 2
      // 137: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 17
      // 13f: goto 14c
      // 142: ldc2_w -3082111174736041227
      // 145: lload 2
      // 146: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: iload 16
      // 14e: ifeq 173
      // 151: instanceof a/gr
      // 154: ifne 217
      // 157: goto 164
      // 15a: ldc2_w -3082111174736041227
      // 15d: lload 2
      // 15e: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: aload 17
      // 166: goto 173
      // 169: ldc2_w -3082111174736041227
      // 16c: lload 2
      // 16d: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: iload 16
      // 175: ifeq 19a
      // 178: instanceof a/F1
      // 17b: ifne 217
      // 17e: goto 18b
      // 181: ldc2_w -3082111174736041227
      // 184: lload 2
      // 185: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: aload 17
      // 18d: goto 19a
      // 190: ldc2_w -3082111174736041227
      // 193: lload 2
      // 194: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: instanceof a/ap
      // 19d: dup
      // 19e: istore 20
      // 1a0: iload 16
      // 1a2: ifeq 1e9
      // 1a5: ifne 1cc
      // 1a8: goto 1b5
      // 1ab: ldc2_w -3082111174736041227
      // 1ae: lload 2
      // 1af: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: iload 20
      // 1b7: sipush 27812
      // 1ba: ldc2_w 6011427857318668360
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic v (IJ)I bsm=a/hJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ixor
      // 1c5: istore 21
      // 1c7: iload 16
      // 1c9: ifne 4f1
      // 1cc: iload 20
      // 1ce: sipush 6873
      // 1d1: ldc2_w 5208086616227978813
      // 1d4: lload 2
      // 1d5: lxor
      // 1d6: invokedynamic v (IJ)I bsm=a/hJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ixor
      // 1dc: goto 1e9
      // 1df: ldc2_w -3082111174736041227
      // 1e2: lload 2
      // 1e3: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: istore 21
      // 1eb: iload 16
      // 1ed: ifne 4f1
      // 1f0: aload 17
      // 1f2: iload 16
      // 1f4: ifeq 224
      // 1f7: goto 204
      // 1fa: ldc2_w -3082111174736041227
      // 1fd: lload 2
      // 1fe: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: athrow
      // 204: instanceof a/HF
      // 207: ifeq 222
      // 20a: goto 217
      // 20d: ldc2_w -3082111174736041227
      // 210: lload 2
      // 211: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: return
      // 218: ldc2_w -3082111174736041227
      // 21b: lload 2
      // 21c: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 17
      // 224: instanceof a/bz
      // 227: iload 16
      // 229: ifeq 266
      // 22c: dup
      // 22d: istore 20
      // 22f: ifne 249
      // 232: iload 20
      // 234: sipush 13480
      // 237: ldc2_w 6218918582240686204
      // 23a: lload 2
      // 23b: lxor
      // 23c: invokedynamic v (IJ)I bsm=a/hJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: ixor
      // 242: istore 21
      // 244: iload 16
      // 246: ifne 4f1
      // 249: iload 20
      // 24b: sipush 31884
      // 24e: ldc2_w 7502037699002136657
      // 251: lload 2
      // 252: lxor
      // 253: invokedynamic v (IJ)I bsm=a/hJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ixor
      // 259: goto 266
      // 25c: ldc2_w -3082111174736041227
      // 25f: lload 2
      // 260: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: istore 21
      // 268: iload 16
      // 26a: ifne 4f1
      // 26d: aload 17
      // 26f: iload 16
      // 271: ifeq 2cf
      // 274: goto 281
      // 277: ldc2_w -3082111174736041227
      // 27a: lload 2
      // 27b: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: athrow
      // 281: instanceof a/Vu
      // 284: ifeq 2cd
      // 287: goto 294
      // 28a: ldc2_w -3082111174736041227
      // 28d: lload 2
      // 28e: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: athrow
      // 294: aload 0
      // 295: bipush 1
      // 296: bipush 0
      // 297: lload 4
      // 299: bipush 1
      // 29a: bipush 4
      // 29b: anewarray 427
      // 29e: dup_x1
      // 29f: swap
      // 2a0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2a3: bipush 3
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x2
      // 2a7: dup_x2
      // 2a8: pop
      // 2a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ac: bipush 2
      // 2ad: swap
      // 2ae: aastore
      // 2af: dup_x1
      // 2b0: swap
      // 2b1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2b4: bipush 1
      // 2b5: swap
      // 2b6: aastore
      // 2b7: dup_x1
      // 2b8: swap
      // 2b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2bc: bipush 0
      // 2bd: swap
      // 2be: aastore
      // 2bf: invokevirtual a/hJ.D ([Ljava/lang/Object;)V
      // 2c2: return
      // 2c3: ldc2_w -3082111174736041227
      // 2c6: lload 2
      // 2c7: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: athrow
      // 2cd: aload 17
      // 2cf: iload 16
      // 2d1: ifeq 2f6
      // 2d4: instanceof a/or
      // 2d7: ifne 366
      // 2da: goto 2e7
      // 2dd: ldc2_w -3082111174736041227
      // 2e0: lload 2
      // 2e1: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: aload 17
      // 2e9: goto 2f6
      // 2ec: ldc2_w -3082111174736041227
      // 2ef: lload 2
      // 2f0: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: athrow
      // 2f6: iload 16
      // 2f8: ifeq 31d
      // 2fb: instanceof a/z0
      // 2fe: ifne 366
      // 301: goto 30e
      // 304: ldc2_w -3082111174736041227
      // 307: lload 2
      // 308: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: athrow
      // 30e: aload 17
      // 310: goto 31d
      // 313: ldc2_w -3082111174736041227
      // 316: lload 2
      // 317: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: athrow
      // 31d: instanceof a/VZ
      // 320: iload 16
      // 322: ifeq 35f
      // 325: dup
      // 326: istore 20
      // 328: ifeq 342
      // 32b: iload 20
      // 32d: sipush 23836
      // 330: ldc2_w 1978673765023373802
      // 333: lload 2
      // 334: lxor
      // 335: invokedynamic v (IJ)I bsm=a/hJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: ixor
      // 33b: istore 21
      // 33d: iload 16
      // 33f: ifne 4f1
      // 342: iload 20
      // 344: sipush 25669
      // 347: ldc2_w 371492988910133399
      // 34a: lload 2
      // 34b: lxor
      // 34c: invokedynamic v (IJ)I bsm=a/hJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: ixor
      // 352: goto 35f
      // 355: ldc2_w -3082111174736041227
      // 358: lload 2
      // 359: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: athrow
      // 35f: istore 21
      // 361: iload 16
      // 363: ifne 4f1
      // 366: return
      // 367: aload 17
      // 369: iload 16
      // 36b: ifeq 390
      // 36e: instanceof a/DF
      // 371: ifeq 3e1
      // 374: goto 381
      // 377: ldc2_w -3082111174736041227
      // 37a: lload 2
      // 37b: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: athrow
      // 381: aload 17
      // 383: goto 390
      // 386: ldc2_w -3082111174736041227
      // 389: lload 2
      // 38a: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: athrow
      // 390: checkcast a/DF
      // 393: astore 18
      // 395: aload 18
      // 397: ldc2_w -3083409094298785951
      // 39a: lload 2
      // 39b: invokedynamic Ô (Ljava/lang/Object;JJ)F bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: fconst_0
      // 3a1: fcmpg
      // 3a2: ifgt 3e0
      // 3a5: aload 0
      // 3a6: bipush 1
      // 3a7: bipush 0
      // 3a8: lload 4
      // 3aa: bipush 1
      // 3ab: bipush 4
      // 3ac: anewarray 427
      // 3af: dup_x1
      // 3b0: swap
      // 3b1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3b4: bipush 3
      // 3b5: swap
      // 3b6: aastore
      // 3b7: dup_x2
      // 3b8: dup_x2
      // 3b9: pop
      // 3ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bd: bipush 2
      // 3be: swap
      // 3bf: aastore
      // 3c0: dup_x1
      // 3c1: swap
      // 3c2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3c5: bipush 1
      // 3c6: swap
      // 3c7: aastore
      // 3c8: dup_x1
      // 3c9: swap
      // 3ca: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3cd: bipush 0
      // 3ce: swap
      // 3cf: aastore
      // 3d0: invokevirtual a/hJ.D ([Ljava/lang/Object;)V
      // 3d3: goto 3e0
      // 3d6: ldc2_w -3082111174736041227
      // 3d9: lload 2
      // 3da: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: athrow
      // 3e0: return
      // 3e1: aload 0
      // 3e2: getfield a/hJ.z La/CEs;
      // 3e5: astore 18
      // 3e7: aload 18
      // 3e9: ifnonnull 3fa
      // 3ec: aconst_null
      // 3ed: goto 41b
      // 3f0: ldc2_w -3082111174736041227
      // 3f3: lload 2
      // 3f4: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: athrow
      // 3fa: aload 0
      // 3fb: aload 17
      // 3fd: lload 12
      // 3ff: aload 18
      // 401: bipush 3
      // 402: anewarray 427
      // 405: dup_x1
      // 406: swap
      // 407: bipush 2
      // 408: swap
      // 409: aastore
      // 40a: dup_x2
      // 40b: dup_x2
      // 40c: pop
      // 40d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 410: bipush 1
      // 411: swap
      // 412: aastore
      // 413: dup_x1
      // 414: swap
      // 415: bipush 0
      // 416: swap
      // 417: aastore
      // 418: invokevirtual a/hJ.l ([Ljava/lang/Object;)La/mz;
      // 41b: astore 19
      // 41d: iload 16
      // 41f: ifeq 4f0
      // 422: aload 19
      // 424: ifnull 4e7
      // 427: goto 434
      // 42a: ldc2_w -3082111174736041227
      // 42d: lload 2
      // 42e: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: athrow
      // 434: aload 0
      // 435: aload 19
      // 437: putfield a/hJ.f La/mz;
      // 43a: iload 16
      // 43c: ifeq 4f0
      // 43f: goto 44c
      // 442: ldc2_w -3082111174736041227
      // 445: lload 2
      // 446: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: athrow
      // 44c: aload 0
      // 44d: aload 19
      // 44f: putfield a/hJ.G La/mz;
      // 452: ldc2_w -3080855158671046737
      // 455: lload 2
      // 456: invokedynamic ï (JJ)La/ia; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: ldc2_w -3088558171320370692
      // 45e: lload 2
      // 45f: invokedynamic Ô (Ljava/lang/Object;JJ)La/jp; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: aload 0
      // 465: aload 18
      // 467: lload 14
      // 469: aload 19
      // 46b: invokedynamic run (La/hJ;La/CEs;JLa/mz;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/hJ.lambda$onPacket$0 (La/CEs;JLa/mz;)V, ()V ]
      // 470: invokeinterface a/jp.execute (Ljava/lang/Runnable;)V 2
      // 475: ldc2_w -3083752645099937298
      // 478: lload 2
      // 479: invokedynamic Ë (JJ)La/mx; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47e: ldc2_w -3080729369876175586
      // 481: lload 2
      // 482: invokedynamic Ô (Ljava/lang/Object;JJ)La/z1; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: aload 19
      // 489: ldc2_w -3088351684830961161
      // 48c: lload 2
      // 48d: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 492: ldc2_w -3083752645099937298
      // 495: lload 2
      // 496: invokedynamic Ë (JJ)La/mx; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49b: ldc2_w -3080729369876175586
      // 49e: lload 2
      // 49f: invokedynamic Ô (Ljava/lang/Object;JJ)La/z1; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: aload 18
      // 4a6: ldc2_w -3081632344315551051
      // 4a9: lload 2
      // 4aa: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: dcmpg
      // 4b0: ifge 4e7
      // 4b3: goto 4c0
      // 4b6: ldc2_w -3082111174736041227
      // 4b9: lload 2
      // 4ba: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: athrow
      // 4c0: aload 0
      // 4c1: lload 6
      // 4c3: bipush 1
      // 4c4: bipush 2
      // 4c5: anewarray 427
      // 4c8: dup_x1
      // 4c9: swap
      // 4ca: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4cd: bipush 1
      // 4ce: swap
      // 4cf: aastore
      // 4d0: dup_x2
      // 4d1: dup_x2
      // 4d2: pop
      // 4d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d6: bipush 0
      // 4d7: swap
      // 4d8: aastore
      // 4d9: invokevirtual a/hJ.e ([Ljava/lang/Object;)V
      // 4dc: return
      // 4dd: ldc2_w -3082111174736041227
      // 4e0: lload 2
      // 4e1: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e6: athrow
      // 4e7: aload 0
      // 4e8: getfield a/hJ.l La/nI;
      // 4eb: aload 1
      // 4ec: invokevirtual a/nI.h (La/Yk;)Z
      // 4ef: pop
      // 4f0: return
      // 4f1: iload 21
      // 4f3: iload 20
      // 4f5: ixor
      // 4f6: sipush 31884
      // 4f9: ldc2_w 7502037699002136657
      // 4fc: lload 2
      // 4fd: lxor
      // 4fe: invokedynamic v (IJ)I bsm=a/hJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: ixor
      // 504: tableswitch 40 0 5 -624 -663 -788 -413 -749 -414
      // 52c: aconst_null
      // 52d: athrow
      // try (34 -> 41): 42 a/Pl
      // try (37 -> 47): 47 a/Pl
      // try (52 -> 70): 71 a/Pl
      // try (54 -> 76): 76 a/Pl
      // try (81 -> 86): 87 a/Pl
      // try (83 -> 92): 93 a/Pl
      // try (97 -> 110): 110 a/Pl
      // try (119 -> 124): 125 a/Pl
      // try (122 -> 130): 131 a/Pl
      // try (135 -> 139): 140 a/Pl
      // try (137 -> 145): 146 a/Pl
      // try (150 -> 154): 155 a/Pl
      // try (152 -> 160): 161 a/Pl
      // try (165 -> 169): 170 a/Pl
      // try (167 -> 175): 176 a/Pl
      // try (183 -> 186): 187 a/Pl
      // try (199 -> 208): 209 a/Pl
      // try (214 -> 219): 220 a/Pl
      // try (216 -> 226): 227 a/Pl
      // try (224 -> 232): 232 a/Pl
      // try (251 -> 260): 261 a/Pl
      // try (266 -> 271): 272 a/Pl
      // try (268 -> 278): 279 a/Pl
      // try (276 -> 317): 317 a/Pl
      // try (322 -> 326): 327 a/Pl
      // try (324 -> 332): 333 a/Pl
      // try (337 -> 341): 342 a/Pl
      // try (339 -> 347): 348 a/Pl
      // try (366 -> 375): 376 a/Pl
      // try (384 -> 389): 390 a/Pl
      // try (387 -> 395): 396 a/Pl
      // try (402 -> 442): 443 a/Pl
      // try (451 -> 455): 455 a/Pl
      // try (484 -> 488): 489 a/Pl
      // try (486 -> 498): 499 a/Pl
      // try (493 -> 540): 541 a/Pl
      // try (503 -> 565): 565 a/Pl
   }

   private native @Nullable mz l(Object[] var1);

   @Override
   public native @Nullable oD f(cC var1);

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hJ.a J
      // 003: ldc2_w 140729169952831
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 116527973654467
      // 00f: lxor
      // 010: dup2
      // 011: bipush 48
      // 013: lushr
      // 014: l2i
      // 015: istore 6
      // 017: dup2
      // 018: bipush 16
      // 01a: lshl
      // 01b: bipush 48
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 7
      // 021: dup2
      // 022: bipush 32
      // 024: lshl
      // 025: bipush 32
      // 027: lushr
      // 028: l2i
      // 029: istore 8
      // 02b: pop2
      // 02c: pop2
      // 02d: ldc2_w -5046502647412503194
      // 030: lload 4
      // 032: invokedynamic ï (JJ)I bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: istore 9
      // 039: aload 0
      // 03a: iload 9
      // 03c: ifeq 067
      // 03f: ldc2_w -5047063006433266102
      // 042: lload 4
      // 044: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ifne 066
      // 04c: goto 05a
      // 04f: ldc2_w -5047843778256714179
      // 052: lload 4
      // 054: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: return
      // 05b: ldc2_w -5047843778256714179
      // 05e: lload 4
      // 060: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: iload 9
      // 069: ifeq 08f
      // 06c: getfield a/hJ.z La/CEs;
      // 06f: ifnull 0a8
      // 072: goto 080
      // 075: ldc2_w -5047843778256714179
      // 078: lload 4
      // 07a: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 0
      // 081: goto 08f
      // 084: ldc2_w -5047843778256714179
      // 087: lload 4
      // 089: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: iload 9
      // 091: ifeq 0b5
      // 094: getfield a/hJ.G La/mz;
      // 097: ifnonnull 0b4
      // 09a: goto 0a8
      // 09d: ldc2_w -5047843778256714179
      // 0a0: lload 4
      // 0a2: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: return
      // 0a9: ldc2_w -5047843778256714179
      // 0ac: lload 4
      // 0ae: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: iload 9
      // 0b7: ifeq 0e5
      // 0ba: getfield a/hJ.M La/PW;
      // 0bd: ldc2_w -5045169385665845375
      // 0c0: lload 4
      // 0c2: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ifne 0e4
      // 0ca: goto 0d8
      // 0cd: ldc2_w -5047843778256714179
      // 0d0: lload 4
      // 0d2: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: return
      // 0d9: ldc2_w -5047843778256714179
      // 0dc: lload 4
      // 0de: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: getfield a/hJ.z La/CEs;
      // 0e8: astore 11
      // 0ea: aload 11
      // 0ec: iload 9
      // 0ee: ifeq 115
      // 0f1: instanceof a/CEs
      // 0f4: ifeq 133
      // 0f7: goto 105
      // 0fa: ldc2_w -5047843778256714179
      // 0fd: lload 4
      // 0ff: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 11
      // 107: goto 115
      // 10a: ldc2_w -5047843778256714179
      // 10d: lload 4
      // 10f: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: astore 10
      // 117: aload 3
      // 118: aload 0
      // 119: aload 2
      // 11a: iload 6
      // 11c: i2c
      // 11d: iload 7
      // 11f: i2s
      // 120: aload 10
      // 122: iload 8
      // 124: invokedynamic run (La/hJ;La/J;CSLa/CEs;I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/hJ.lambda$submit$0 (La/J;CSLa/CEs;I)V, ()V ]
      // 129: ldc2_w -5044053089442894479
      // 12c: lload 4
      // 12e: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/hJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: return
      // try (33 -> 40): 41 a/Pl
      // try (36 -> 46): 46 a/Pl
      // try (51 -> 55): 56 a/Pl
      // try (53 -> 61): 62 a/Pl
      // try (66 -> 70): 71 a/Pl
      // try (68 -> 76): 76 a/Pl
      // try (81 -> 88): 89 a/Pl
      // try (83 -> 94): 94 a/Pl
      // try (101 -> 106): 107 a/Pl
      // try (104 -> 112): 113 a/Pl
   }

   @EventHandler
   public native void R(JL var1);

   @EventHandler
   public native void Q(Y5 var1);

   private native CEs H(Object[] var1);

   public native boolean s();

   private native void B(Object[] var1);

   private native void e(Object[] var1);

   private native int A(long var1, mZ var3);

   private native void D(Object[] var1);

   private native boolean v(Object[] var1);

   private native boolean R(Object[] var1);

   private native boolean Z(Object[] var1);

   @EventHandler
   public native void B(Yn var1);

   private native void u(Object[] var1);

   private native void N(Object[] var1);

   @Generated
   public native bJ l();

   @Generated
   public native bJ m();

   @Generated
   public native bJ e();

   @Generated
   public native bN N();

   @Generated
   public native AQ e();

   @Generated
   public native bN L();

   @Generated
   public native bN C();

   @Generated
   public native bN R();

   @Generated
   public native bZ P();

   @Generated
   public native ri g();

   @Generated
   public native ri T();

   @Generated
   public native AQ E();

   @Generated
   public native bJ o();

   @Generated
   public native PW A();

   @Generated
   public native aZ B();

   @Generated
   public native aZ R();

   @Generated
   public native aZ m();

   @Generated
   public native nI p();

   @Generated
   public native CEs j();

   @Generated
   public native mz y();

   @Generated
   public native mz L();

   @Generated
   public native int F();

   @Generated
   public native int D();

   @Generated
   public native dp A();

   static {
      Loader.initClass(hJ.class);
      _4f367a64363ae539ec6af908401b624c();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _4f367a64363ae539ec6af908401b624c();
}
