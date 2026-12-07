/*
 * Module: Mace Aura
 * ID: 120
 * Category: COMBAT
 * Description: Automatically attacks nearby targets with a mace
 *
 * Recovered from grim-client-5.0.jar (class a.hh).
 * Recovered surface: 18 field(s), 26 method(s), 22 native.
 * Member dump: 24 field(s), 44 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class MaceAura extends xC implements zC, F5 {
    // ---- Settings ----
    private final bN minFallDistance; // Min Fall Distance
    private final bv targets; // Targets
    private final bu targetOptions; // Target Options
    private final rR ignoreFriends; // Ignore Friends
    private final rR ignoreNaked; // Ignore Naked
    private final rR ignoreInDamageTick; // Ignore In Damage Tick
    private final b2 ignoreInDamageTick2; // Ignore In Damage Tick
    private final bN hitDistance; // Hit Distance
    private final AQ changeArmor; // Change Armor

    // ---- Runtime fields ----
    private Aw f;
    private bt M;
    private AV G;
    private A5 a;
    private Fc g;
    private d3 r;
    private zr E;

    public MaceAura() {
        super(eu.B(120, false, zO.c));
        this.minFallDistance = new bN(this, "Min Fall Distance"); // options: 0.1, 1.5, 12.0, 4.0
        this.targets = new bv(this, "Targets");
        this.targetOptions = new bu(this, "Target Options");
        this.ignoreFriends = new rR(this.targetOptions, "Ignore Friends");
        this.ignoreNaked = new rR(this.targetOptions, "Ignore Naked");
        this.ignoreInDamageTick = new rR(this.targetOptions, "Ignore In Damage Tick");
        this.ignoreInDamageTick2 = new b2(this, "Ignore In Damage Tick");
        this.hitDistance = new bN(this, "Hit Distance"); // options: 0.01, 2.5, 5.0, 3.0
        this.changeArmor = new AQ(this, "Change Armor");
        this.f = new Aw(this);
        this.M = new bt(this);
        this.G = new AV(this);
        this.g = new Fc();
        this.r = new d3();
    }

    // native EA: 0x46ef39fb6bf0 (j2cc_a_hh_W_1)
    public native void W();

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == obfuscatedCall("G", 8336907111658803517L, 0x1ed646f673bcL)) {
                return obfuscatedCall("G", 8334180714206656721L, 0x1ed646f673bcL);
            }
        } catch (Pl var4) {
            throw obfuscatedCall("À", var4, 8334117187898197633L, 0x1ed646f673bcL);
        }

        return null;
    }

    public void x(cC var1, J var2, Dw var3) {
        obfuscatedCall("o", this.a, obfuscatedCall("o", var3, -5047584210623546337L, 0x2febd8b1b9e4L), -5050163344354609037L, 0x2febd8b1b9e4L);
    }

    @EventHandler
    // native EA: 0x46ef39fb6f30 (j2cc_a_hh_u_4)
    public native void u(Yr var1);

    @EventHandler
    // native EA: 0x46ef39fb7050 (j2cc_a_hh_e_5)
    public native void e(Y4 var1);

    @EventHandler
    // native EA: 0x46ef39fc29f0 (j2cc_a_hh_a_6)
    public native void a(Y5 var1);

    // native EA: 0x46ef39fd0f80 (j2cc_a_hh_S_7)
    public native boolean S();

    // native EA: 0x46ef39fd0f90 (j2cc_a_hh_l_8)
    public native dy l();

    // native EA: 0x46ef39fd9870 (j2cc_a_hh_O_9)
    public native boolean O();

    // native EA: 0x46ef39fdc540 (j2cc_a_hh_J_10)
    public native float J();

    // native EA: 0x46ef39fdd9e0 (j2cc_a_hh_e_11)
    private native void e(Object[] var1);

    // native EA: 0x46ef39fe05a0 (j2cc_a_hh_r_12)
    private native mz r(Object[] var1);

    // native EA: 0x46ef39fe6840 (j2cc_a_hh_k_13)
    private native void k(Object[] var1);

    // native EA: 0x46ef39fed5e0 (j2cc_a_hh_R_14)
    private native CJA R(Object[] var1);

    // native EA: 0x46ef39fef8c0 (j2cc_a_hh_i_15)
    private native void i(Object[] var1);

    // native EA: 0x46ef39ff8110 (j2cc_a_hh_W_16)
    private native boolean W(Object[] var1);

    // native EA: 0x46ef39ffea70 (j2cc_a_hh_s_17)
    private native void s(Object[] var1);

    // native EA: 0x46ef39fffca0 (j2cc_a_hh_T_18)
    private native void T(Object[] var1);

    private boolean f(Object[] var1) {
        int var4 = (Integer)var1[0];
        int var2 = (Integer)var1[2];
        int var3 = (Integer)var1[1];
        long var5 = ((long)var4 << 32 | (long)var3 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ b;
        boolean var7 = obfuscatedCall("À", -8708382062749016673L, var5);

        try {
            double var9;
            int var10000 = (
                        var9 = obfuscatedCall("o", obfuscatedCall("o", obfuscatedCall("G", -8702730666774557638L, var5), -8707765421357099831L, var5), -8709917349700315582L, var5)
                            - obfuscatedCall("o", this.minFallDistance, -8708112358239512490L, var5)
                    )
                    == 0.0
                ? 0
                : (var9 < 0.0 ? -1 : 1);
            if (!var7) {
                return (boolean)var10000;
            }

            if (var10000 >= 0) {
                return (boolean)1;
            }
        } catch (Pl var8) {
            throw obfuscatedCall("À", var8, -8709491769920278008L, var5);
        }

        return (boolean)0;
    }

    // native EA: 0x46ef3a00b3c0 (j2cc_a_hh_v_20)
    private native boolean v(Object[] var1);

    // native EA: 0x46ef3a00e120 (j2cc_a_hh_X_21)
    private native boolean X(Object[] var1);

    // native EA: 0x46ef3a0147f0 (j2cc_a_hh_u_22)
    private native zr u(Object[] var1);

    // native EA: 0x46ef3a01d440 (j2cc_a_hh_S_23)
    private native float S(Object[] var1);

    // native EA: 0x46ef3a01fec0 (j2cc_a_hh_E_24)
    private void E(Object[] arg0) {
    if (this.g != 0) {
    this.g.A();
    this.E = 0;
    }
    }

    // native EA: 0x46ef3a020150 (j2cc_a_hh_N_25)
    public zr N() {
    return this.E;
    }

}
