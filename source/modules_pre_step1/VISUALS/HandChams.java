/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Hand Chams (id 132)
 * Category: VISUALS
 * Original class: a.Uq
 * Description: Customizes hand colors and transparency
 *
 * Recovered surface: 28 field(s), 38 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 4.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class HandChams extends xC implements F5 {
    private final bZ selectSetting;
    private final ri modeEntry;
    private final AG colorSetting;
    private final bZ selectSetting2;
    private final ri modeEntry2;
    private final ri modeEntry3;
    private final ri modeEntry4;
    private final ri modeEntry5;
    private final AG colorSetting2;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final bN sliderSetting3;
    private final bN sliderSetting4;
    private final bN sliderSetting5;
    private final bN sliderSetting6;
    private final bN sliderSetting7;
    private final QU q;
    private final ri modeEntry6;
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final AG colorSetting3;
    private final BT U;
    private final AQ modeSetting;
    private final Am L;
    private J s;
    private Yj z;
    private final a9 h;

    public HandChams() {
        // Body not recovered from the recovered class file.
    }

    @EventHandler
    public void G(Yj param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.o) {
                return oD.x;
            }
        } catch (Pl var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public boolean D() {
        return this.k() && ia.N().L().e().e();
    }

    private void G() {
        ia.N()
            .z()
            .i(
                this.h,
                new w6(C0b.k(this.colorSetting.C()), C0b.k(this.colorSetting2.C()), this.selectSetting2.X(), this.sliderSetting2.c(), this.sliderSetting3.O(), this.sliderSetting.O(), this.sliderSetting4.O(), this.sliderSetting5.O(), this.sliderSetting6.O(), this.sliderSetting7.O())
            );
    }

    private boolean A(Object[] var1) {
        return this.q.l();
    }

    private void h() {
        this.L.q(this.h, this.U.F().c());
    }

    private void w(long var1) {

        CEv var10000;
        a9 var10001;
        pD var10002;
        float var10003;
        float var10004;
        float var10005;
{
            
                var10000 = ia.N().z();
                var10001 = this.h;
                var10002 = this.colorSetting3.C();
                var10003 = this.U.j().O();
                var10004 = this.U.R().O();
                if ((Boolean)this.modeSetting.f()) {
                    var10005 = 1.0F;
                    /* exit block */;
                }

            var10005 = 0.0F;
        }

        var10000.S(var10001, var10002, var10003, var10004, var10005, this.U.F().c());
    }

    private void Y(Object[] var1) {
        Yj var2 = (Yj)var1[0];
        ia.N().z().w(this.h, () -> ia.N().i().c(var2.m(), var2.Q()));
    }

    public bZ u() {
        return this.selectSetting;
    }

    public ri D() {
        return this.modeEntry;
    }

    public AG d() {
        return this.colorSetting;
    }

    public bZ A() {
        return this.selectSetting2;
    }

    public ri G() {
        return this.modeEntry2;
    }

    public ri V() {
        return this.modeEntry3;
    }

    public ri R() {
        return this.modeEntry4;
    }

    public ri h() {
        return this.modeEntry5;
    }

    public AG r() {
        return this.colorSetting2;
    }

    public bN I() {
        return this.sliderSetting;
    }

    public bN H() {
        return this.sliderSetting2;
    }

    public bN c() {
        return this.sliderSetting3;
    }

    public bN A() {
        return this.sliderSetting4;
    }

    public bN i() {
        return this.sliderSetting5;
    }

    public bN U() {
        return this.sliderSetting6;
    }

    public bN O() {
        return this.sliderSetting7;
    }

    public QU S() {
        return this.q;
    }

    public ri t() {
        return this.modeEntry6;
    }

    public bu p() {
        return this.groupSetting;
    }

    public rR W() {
        return this.groupOption;
    }

    public rR N() {
        return this.groupOption2;
    }

    public AG l() {
        return this.colorSetting3;
    }

    public BT r() {
        return this.U;
    }

    public AQ M() {
        return this.modeSetting;
    }

    public Am l() {
        return this.L;
    }

    public J O() {
        return this.s;
    }

    public Yj B() {
        return this.z;
    }

    public a9 S() {
        return this.h;
    }

}
