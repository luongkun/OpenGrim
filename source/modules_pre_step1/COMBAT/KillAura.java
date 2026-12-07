/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Kill Aura (id 5)
 * Category: COMBAT
 * Original class: a.hu
 * Description: Automatically attacks nearby entities
 *
 * Recovered surface: 43 field(s), 67 method(s).
 * Member dump: 52 field(s), 92 method(s) (module_members.csv).
 * Native core: 60 native declaration(s); 60/60 annotated with exact native-core EAs.
 * Unrecovered bodies: 3.
 * Setting labels, option tables and constructor initialisers live in
 * the client's encrypted constant pool; settings are declared by type
 * but their labels, options and defaults were not recovered offline.
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class KillAura extends xC implements zC, F5 {
    private final bN numberSetting;
    private final bZ modeSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final AV sectionAV;
    private final bZ modeSetting2;
    private final ri modeEntry3;
    private final ri modeEntry4;
    private final ri modeEntry5;
    private final bZ modeSetting3;
    private final ri modeEntry6;
    private final ri modeEntry7;
    private final ri modeEntry8;
    private final bZ modeSetting4;
    private final ri modeEntry9;
    private final ri modeEntry10;
    private final bJ rangeSetting;
    private final bJ rangeSetting2;
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final rR groupOption3;
    private final bu groupSetting2;
    private final rR groupOption4;
    private final rR groupOption5;
    private final rR groupOption6;
    private final rR groupOption7;
    private final rR groupOption8;
    private final bv targetListSetting;
    private final AL sectionAL;
    private final bN numberSetting2;
    private final b2 modeSettingB2;
    private final bt modeSettingBt;
    private final AQ boolSetting;
    private final Aw sectionAw;
    private final bZ modeSetting5;
    private final ri modeEntry11;
    private final ri modeEntry12;
    private final A5 sectionA5;
    private final d3 s;
    private final Fc h;
    private zr xt;
    private TU X;

    public KillAura() {
        // Body not recovered.
    }

    public native void W();   // native-core EA 0x46ef3abdb180

    @Nullable
    public oD f(cC var1) {
        if (var1 == cC.A) {
            return oD.Q;
        }
        return null;
    }

    public void x(cC var1, J var2, Dw var3) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    @EventHandler
    public native void N(Y4 var1);   // native-core EA 0x46ef3abdb4b0

    @EventHandler(priority = Priority.HIGH)
    public native void p(Y5 var1);   // native-core EA 0x46ef3abf6b80

    @EventHandler
    public native void H(JT var1);   // native-core EA 0x46ef3abf9150

    public native boolean O();   // native-core EA 0x46ef3ac012b0

    public native float J();   // native-core EA 0x46ef3ac03fe0

    public native RL j();   // native-core EA 0x46ef3ac043e0

    public native dy l();   // native-core EA 0x46ef3ac04570

    private native int d(Object[] var1);   // native-core EA 0x46ef3ac06e20

    private native CEp d(Object[] var1);   // native-core EA 0x46ef3ac0a1a0

    private native lQ X(Object[] var1);   // native-core EA 0x46ef3ac0ac40

    private native float N(Object[] var1);   // native-core EA 0x46ef3ac0b100

    private native int p(Object[] var1);   // native-core EA 0x46ef3ac0b690

    private native boolean E(Object[] var1);   // native-core EA 0x46ef3ac0bc50

    private native zr P(Object[] var1);   // native-core EA 0x46ef3ac1f9b0

    public native boolean n();   // native-core EA 0x46ef3ac26320

    private native void H(Object[] var1);   // native-core EA 0x46ef3ac26dc0

    private native CJA d(Object[] var1);   // native-core EA 0x46ef3ac27c10

    private native void F(Object[] var1);   // native-core EA 0x46ef3ac2c210

    private native float v(Object[] var1);   // native-core EA 0x46ef3ac33b50

    private native float o(Object[] var1);   // native-core EA 0x46ef3ac3ab10

    public native bN g();   // native-core EA 0x46ef3ac41dc0

    public native bZ J();   // native-core EA 0x46ef3ac41ec0

    public native ri j();   // native-core EA 0x46ef3ac41fc0

    public native ri T();   // native-core EA 0x46ef3ac420c0

    public AV x() {
        return this.sectionAV;
    }

    public native bZ h();   // native-core EA 0x46ef3ac421c0

    public native ri U();   // native-core EA 0x46ef3ac422c0

    public native ri X();   // native-core EA 0x46ef3ac423c0

    public native ri y();   // native-core EA 0x46ef3ac424c0

    public native bZ I();   // native-core EA 0x46ef3ac425c0

    public native ri Y();   // native-core EA 0x46ef3ac426c0

    public native ri D();   // native-core EA 0x46ef3ac427c0

    public native ri m();   // native-core EA 0x46ef3ac428c0

    public native bZ w();   // native-core EA 0x46ef3ac429c0

    public native ri O();   // native-core EA 0x46ef3ac42ac0

    public native ri z();   // native-core EA 0x46ef3ac42bc0

    public bJ x() {
        return this.rangeSetting;
    }

    public native bJ z();   // native-core EA 0x46ef3ac42cc0

    public native bu w();   // native-core EA 0x46ef3ac42dc0

    public native rR V();   // native-core EA 0x46ef3ac42ec0

    public native rR h();   // native-core EA 0x46ef3ac42fc0

    public native rR t();   // native-core EA 0x46ef3ac430c0

    public native bu d();   // native-core EA 0x46ef3ac431c0

    public native rR O();   // native-core EA 0x46ef3ac432c0

    public native rR s();   // native-core EA 0x46ef3ac433c0

    public native rR W();   // native-core EA 0x46ef3ac434c0

    public native rR l();   // native-core EA 0x46ef3ac435c0

    public native rR p();   // native-core EA 0x46ef3ac436c0

    public native bv g();   // native-core EA 0x46ef3ac437c0

    public native AL c();   // native-core EA 0x46ef3ac438c0

    public native bN B();   // native-core EA 0x46ef3ac439c0

    public native b2 j();   // native-core EA 0x46ef3ac43ac0

    public native bt q();   // native-core EA 0x46ef3ac43bc0

    public native AQ l();   // native-core EA 0x46ef3ac43cc0

    public native Aw b();   // native-core EA 0x46ef3ac43dc0

    public bZ f() {
        return this.modeSetting5;
    }

    public native ri t();   // native-core EA 0x46ef3ac43ec0

    public native ri W();   // native-core EA 0x46ef3ac43fc0

    public native A5 I();   // native-core EA 0x46ef3ac440c0

    public native d3 v();   // native-core EA 0x46ef3ac441c0

    public native Fc d();   // native-core EA 0x46ef3ac442c0

    public TU x() {
        return this.X;
    }

    public native zr N();   // native-core EA 0x46ef3ac443c0
}
