/*
 * Module: Backtrack
 * ID: 9
 * Category: COMBAT
 * Description: Delays incoming packets for an advantage
 *
 * Recovered from grim-client-5.0.jar (class a.hJ).
 * Recovered surface: 25 field(s), 46 method(s), 43 native.
 * Member dump: 32 field(s), 71 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class Backtrack extends xC implements F5 {
    private static <T> T c(String site, Object... args) { return rec.support.NativeMember.access(Backtrack.class, site, args); }
    private static <T> T a(String site, Object... args) { return rec.support.NativeMember.decoder(Backtrack.class, site, args); }

    // ---- Settings ----
    private final bJ minMaxDistance; // Min-Max Distance
    private final bJ latency; // Latency
    private final bJ trackDelay; // Track Delay
    private final bN chance; // Chance
    private final AQ pauseOnHurtTime; // Pause On Hurt Time
    private final bN hurtTime; // Hurt Time
    private final bN lastAttackTime; // Last Attack Time
    private final bN targetDelay; // Target Delay
    private final bZ targetMode; // Target Mode
    private final ri hit; // Hit
    private final ri distance; // Distance
    private final AQ delayKnockback; // Delay Knockback
    private final bJ knockDelay; // Knock Delay

    // ---- Runtime fields ----
    private PW M;
    private aZ V;
    private aZ X;
    private aZ L;
    private nI l;
    private CEs z;
    private mz f;
    private mz G;
    private int q;
    private int w;
    private boolean j;
    private dp A;

    public Backtrack() {
        super(eu.B(9, false, zO.c).A(false));
        this.minMaxDistance = new bJ(this, "Min-Max Distance"); // options: 0.1, 0.0, 10.0, 2.0, 3.5
        this.latency = new bJ(this, "Latency"); // options: 10.0, 0.0, 2500.0, 100.0, 500.0
        this.trackDelay = new bJ(this, "Track Delay"); // options: 10.0, 0.0, 2000.0, 500.0, 500.0
        this.chance = new bN(this, "Chance"); // options: 1.0, 1.0, 100.0, 100.0
        this.pauseOnHurtTime = new AQ(this, "Pause On Hurt Time");
        this.hurtTime = new bN(this, "Hurt Time"); // options: 1.0, 0.0, 10.0, 3.0
        this.lastAttackTime = new bN(this, "Last Attack Time"); // options: 10.0, 0.0, 5000.0, 1000.0
        this.targetDelay = new bN(this, "Target Delay"); // options: 10.0, 0.0, 2000.0, 150.0
        this.targetMode = new bZ(this, "Target Mode");
        this.hit = new ri(this.targetMode, "Hit");
        this.distance = new ri(this.targetMode, "Distance");
        this.delayKnockback = new AQ(this, "Delay Knockback");
        this.knockDelay = new bJ(this, "Knock Delay"); // options: 25.0, 0.0, 9000.0, 2500.0, 2500.0
        this.A = new dp();
    }

    // native EA: 0x46ef3a16be60 (j2cc_a_hJ_R_1)
    public native void R();

    // native EA: 0x46ef3a16d2b0 (j2cc_a_hJ_W_2)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a170520 (j2cc_a_hJ_b_3)
    public native void b(Yr var1);

    @EventHandler
    public void x(Yo param1) {
        block104: {
            block112: {
                block110: {
                    block109: {
                        block107: {
                            block108: {
                                block111: {
                                    block105: {
                                        block103: {
                                            block102: {
                                                block101: {
                                                    block100: {
                                                        block99: {
                                                            block98: {
                                                                block97: {
                                                                    block95: {
                                                                        block93: {
                                                                            v0 = local2_2 = Backtrack.a ^ 51802756099319L;
                                                                            local4_3 = v0 ^ 45705420910258L;
                                                                            local6_4 = v0 ^ 36645311402155L;
                                                                            local8_5 = v0 ^ 29115358465431L;
                                                                            local10_6 = v0 ^ 86152497881324L;
                                                                            local12_7 = v0 ^ 60735171976394L;
                                                                            local14_8 = v0 ^ 93845750198951L;
                                                                            local16_9 = Backtrack.c("\u00ef", (long)-3080628758946274898L, (long)local2_2);
                                                                            try {
                                                                                try {
                                                                                    v1 = this;
                                                                                    if (local16_9 == false) break block93;
                                                                                    if (Backtrack.c("\u00d4", (Object)v1, (long)-3081189966214538622L, (long)local2_2) == false) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                catch (Pl v2) {
                                                                                    throw Backtrack.c("\u00ef", (Object)v2, (long)-3082111174736041227L, (long)local2_2);
                                                                                }
                                                                            }
                                                                            catch (Pl v3) {
                                                                                throw Backtrack.c("\u00ef", (Object)v3, (long)-3082111174736041227L, (long)local2_2);
                                                                            }
                                                                            v1 = this;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (local16_9 == false) break block95;
                                                                                v4 = new Object[1];
                                                                                v4[0] = local8_5;
                                                                                v1.u(v4);
                                                                                if (Backtrack.c("\u00d4", (Object)local1_1, (long)-3084751650101175934L, (long)local2_2) != false) {
                                                                                    return;
                                                                                }
                                                                            }
                                                                            catch (Pl v5) {
                                                                                throw Backtrack.c("\u00ef", (Object)v5, (long)-3082111174736041227L, (long)local2_2);
                                                                            }
                                                                        }
                                                                        catch (Pl v6) {
                                                                            throw Backtrack.c("\u00ef", (Object)v6, (long)-3082111174736041227L, (long)local2_2);
                                                                        }
                                                                        v1 = this;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (local16_9 == false) break block97;
                                                                            if (!v1.l.i()) break block98;
                                                                        }
                                                                        catch (Pl v7) {
                                                                            throw Backtrack.c("\u00ef", (Object)v7, (long)-3082111174736041227L, (long)local2_2);
                                                                        }
                                                                        v1 = this;
                                                                    }
                                                                    catch (Pl v8) {
                                                                        throw Backtrack.c("\u00ef", (Object)v8, (long)-3082111174736041227L, (long)local2_2);
                                                                    }
                                                                }
                                                                try {
                                                                    v9 = new Object[1];
                                                                    v9[0] = local10_6;
                                                                    if (!v1.Z(v9)) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (Pl v10) {
                                                                    throw Backtrack.c("\u00ef", (Object)v10, (long)-3082111174736041227L, (long)local2_2);
                                                                }
                                                            }
                                                            local17_10 = Backtrack.c("\u00d4", (Object)local1_1, (long)-3083986047572929583L, (long)local2_2);
                                                            try {
                                                                try {
                                                                    v11 = local17_10;
                                                                    if (local16_9 == false) break block99;
                                                                    if (v11 instanceof W4 != false) return;
                                                                }
                                                                catch (Pl v12) {
                                                                    throw Backtrack.c("\u00ef", (Object)v12, (long)-3082111174736041227L, (long)local2_2);
                                                                }
                                                                v11 = local17_10;
                                                            }
                                                            catch (Pl v13) {
                                                                throw Backtrack.c("\u00ef", (Object)v13, (long)-3082111174736041227L, (long)local2_2);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (local16_9 == false) break block100;
                                                                if (v11 instanceof MX != false) return;
                                                            }
                                                            catch (Pl v14) {
                                                                throw Backtrack.c("\u00ef", (Object)v14, (long)-3082111174736041227L, (long)local2_2);
                                                            }
                                                            v11 = local17_10;
                                                        }
                                                        catch (Pl v15) {
                                                            throw Backtrack.c("\u00ef", (Object)v15, (long)-3082111174736041227L, (long)local2_2);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (local16_9 == false) break block101;
                                                            if (v11 instanceof gr != false) return;
                                                        }
                                                        catch (Pl v16) {
                                                            throw Backtrack.c("\u00ef", (Object)v16, (long)-3082111174736041227L, (long)local2_2);
                                                        }
                                                        v11 = local17_10;
                                                    }
                                                    catch (Pl v17) {
                                                        throw Backtrack.c("\u00ef", (Object)v17, (long)-3082111174736041227L, (long)local2_2);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (local16_9 == false) break block102;
                                                        if (v11 instanceof F1 != false) return;
                                                    }
                                                    catch (Pl v18) {
                                                        throw Backtrack.c("\u00ef", (Object)v18, (long)-3082111174736041227L, (long)local2_2);
                                                    }
                                                    v11 = local17_10;
                                                }
                                                catch (Pl v19) {
                                                    throw Backtrack.c("\u00ef", (Object)v19, (long)-3082111174736041227L, (long)local2_2);
                                                }
                                            }
                                            v20 = local20_11 = v11 instanceof ap;
                                            try {
                                                if (local16_9 == false) break block103;
                                                if (v20 == 0) {
                                                }

                                            }
                                            catch (Pl v21) {
                                                throw Backtrack.c("\u00ef", (Object)v21, (long)-3082111174736041227L, (long)local2_2);
                                            }
                                            local21_12 = local20_11 ^ Backtrack.b("v", (int)27812, (long)(6011427857318668360L ^ local2_2));
                                            try {
                                                if (local16_9 != false) break block104;

                                                // 2 sources

                                                v20 = local20_11 ^ Backtrack.b("v", (int)6873, (long)(5208086616227978813L ^ local2_2));
                                            }
                                            catch (Pl v22) {
                                                throw Backtrack.c("\u00ef", (Object)v22, (long)-3082111174736041227L, (long)local2_2);
                                            }
                                        }
                                        local21_12 = v20;
                                        try {
                                            try {
                                                try {
                                                    if (local16_9 != false) break block104;

                                                    // 2 sources

                                                    while (true) {
                                                        v23 = local17_10;
                                                        if (local16_9 == false) break block105;
                                                        break;
                                                    }
                                                }
                                                catch (Pl v24) {
                                                    throw Backtrack.c("\u00ef", (Object)v24, (long)-3082111174736041227L, (long)local2_2);
                                                }
                                                if (v23 instanceof HF) {
                                                    return;
                                                }
                                            }
                                            catch (Pl v25) {
                                                throw Backtrack.c("\u00ef", (Object)v25, (long)-3082111174736041227L, (long)local2_2);
                                            }
                                        }
                                        catch (Pl v26) {
                                            throw Backtrack.c("\u00ef", (Object)v26, (long)-3082111174736041227L, (long)local2_2);
                                        }
                                        v23 = local17_10;
                                    }
                                    v27 = v23 instanceof bz;
                                    if (local16_9 == false) break block111;
                                    local20_11 = v27;
                                    if (v27 != 0) {}
                                    local21_12 = local20_11 ^ Backtrack.b("v", (int)13480, (long)(6218918582240686204L ^ local2_2));
                                    try {
                                        if (local16_9 != false) break block104;

                                        // 2 sources

                                        v27 = local20_11 ^ Backtrack.b("v", (int)31884, (long)(7502037699002136657L ^ local2_2));
                                    }
                                    catch (Pl v28) {
                                        throw Backtrack.c("\u00ef", (Object)v28, (long)-3082111174736041227L, (long)local2_2);
                                    }
                                }
                                local21_12 = v27;
                                try {
                                    try {
                                        try {
                                            if (local16_9 != false) break block104;

                                            // 2 sources

                                            while (true) {
                                                v29 = local17_10;
                                                if (local16_9 == false) break block107;
                                                break;
                                            }
                                        }
                                        catch (Pl v30) {
                                            throw Backtrack.c("\u00ef", (Object)v30, (long)-3082111174736041227L, (long)local2_2);
                                        }
                                        if (!(v29 instanceof Vu)) break block108;
                                        ;
                                    }
                                    catch (Pl v31) {
                                        throw Backtrack.c("\u00ef", (Object)v31, (long)-3082111174736041227L, (long)local2_2);
                                    }
                                }
                                catch (Pl v32) {
                                    throw Backtrack.c("\u00ef", (Object)v32, (long)-3082111174736041227L, (long)local2_2);
                                }
                            }
                            v29 = local17_10;
                        }
                        try {
                            try {
                                if (local16_9 == false) break block109;
                                if (v29 instanceof or != false) return;
                            }
                            catch (Pl v33) {
                                throw Backtrack.c("\u00ef", (Object)v33, (long)-3082111174736041227L, (long)local2_2);
                            }
                            v29 = local17_10;
                        }
                        catch (Pl v34) {
                            throw Backtrack.c("\u00ef", (Object)v34, (long)-3082111174736041227L, (long)local2_2);
                        }
                    }
                    try {
                        try {
                            if (local16_9 == false) break block110;
                            if (v29 instanceof z0 != false) return;
                        }
                        catch (Pl v35) {
                            throw Backtrack.c("\u00ef", (Object)v35, (long)-3082111174736041227L, (long)local2_2);
                        }
                        v29 = local17_10;
                    }
                    catch (Pl v36) {
                        throw Backtrack.c("\u00ef", (Object)v36, (long)-3082111174736041227L, (long)local2_2);
                    }
                }
                v37 = v29 instanceof VZ;
                if (local16_9 == false) break block112;
                local20_11 = v37;
                if (v37 == 0) {}
                local21_12 = local20_11 ^ Backtrack.b("v", (int)23836, (long)(1978673765023373802L ^ local2_2));
                try {
                    if (local16_9 != false) break block104;

                    // 2 sources

                    v37 = local20_11 ^ Backtrack.b("v", (int)25669, (long)(371492988910133399L ^ local2_2));
                }
                catch (Pl v38) {
                    throw Backtrack.c("\u00ef", (Object)v38, (long)-3082111174736041227L, (long)local2_2);
                }
            }
            local21_12 = v37;
            if (local16_9 == false) {
                return;
            }
        }
        switch (local21_12 ^ local20_11 ^ Backtrack.b("v", (int)31884, (long)(7502037699002136657L ^ local2_2))) {
            case 2: {
                continue;
            }
            case 4: {
                return;
            }
            case 1: {
                continue;
            }
            case 0: // 2 sources

            {
                v39 = new Object[4];
                v39[3] = true;
                v39[2] = local4_3;
                v39[1] = false;
                v39[0] = true;
                this.targetMode(v39);
                return;
            }
            case 5: {
                return;
            }
            case 3: {
                try {
                    try {
                        v40 = local17_10;
                        if (local16_9 == false) {}
                        if (v40 instanceof DF) {
                        }

                    }
                    catch (Pl v41) {
                        throw Backtrack.c("\u00ef", (Object)v41, (long)-3082111174736041227L, (long)local2_2);
                    }
                    v40 = local17_10;
                }
                catch (Pl v42) {
                    throw Backtrack.c("\u00ef", (Object)v42, (long)-3082111174736041227L, (long)local2_2);
                }

                // 2 sources

                local18_13 = (DF)v40;
                try {
                    if (!(Backtrack.c("\u00d4", (Object)local18_13, (long)-3083409094298785951L, (long)local2_2) <= 0.0f)) return;
                    v43 = new Object[4];
                    v43[3] = true;
                    v43[2] = local4_3;
                    v43[1] = false;
                    v43[0] = true;
                    this.targetMode(v43);
                    return;
                }
                catch (Pl v44) {
                    throw Backtrack.c("\u00ef", (Object)v44, (long)-3082111174736041227L, (long)local2_2);
                }

                // 1 sources

                local18_14 = this.z;
                try {
                    if (local18_14 != null) {}
                    v45 = null;

                }
                catch (Pl v46) {
                    throw Backtrack.c("\u00ef", (Object)v46, (long)-3082111174736041227L, (long)local2_2);
                }

                // 1 sources

                v47 = new Object[3];
                v47[2] = local18_14;
                v47[1] = local12_7;
                v47[0] = local17_10;
                v45 = this.l(v47);

                // 2 sources

                local19_15 = v45;
                try {
                    try {
                        try {
                            try {
                                if (local16_9 == false) return;
                                if (local19_15 != null) {
                                }

                            }
                            catch (Pl v48) {
                                throw Backtrack.c("\u00ef", (Object)v48, (long)-3082111174736041227L, (long)local2_2);
                            }
                            this.f = local19_15;
                            if (local16_9 == false) return;
                        }
                        catch (Pl v49) {
                            throw Backtrack.c("\u00ef", (Object)v49, (long)-3082111174736041227L, (long)local2_2);
                        }
                        this.G = local19_15;
                        Backtrack.c("\u00d4", (Object)Backtrack.c("\u00ef", (long)-3080855158671046737L, (long)local2_2), (long)-3088558171320370692L, (long)local2_2).execute((Runnable)null);
                        if (Backtrack.c("\u00d4", (Object)Backtrack.c("\u00d4", (Object)Backtrack.c("\u00cb", (long)-3083752645099937298L, (long)local2_2), (long)-3080729369876175586L, (long)local2_2), (Object)local19_15, (long)-3088351684830961161L, (long)local2_2) < Backtrack.c("\u00d4", (Object)Backtrack.c("\u00d4", (Object)Backtrack.c("\u00cb", (long)-3083752645099937298L, (long)local2_2), (long)-3080729369876175586L, (long)local2_2), (Object)local18_14, (long)-3081632344315551051L, (long)local2_2)) {
                        }

                    }
                    catch (Pl v50) {
                        throw Backtrack.c("\u00ef", (Object)v50, (long)-3082111174736041227L, (long)local2_2);
                    }
                    v51 = new Object[2];
                    v51[1] = true;
                    v51[0] = local6_4;
                    this.e(v51);
                    return;
                }
                catch (Pl v52) {
                    throw Backtrack.c("\u00ef", (Object)v52, (long)-3082111174736041227L, (long)local2_2);
                }

                // 2 sources

                this.l.h((Yk)local1_1);
                return;
            }
        }
        throw null;
    }

    @Nullable
    // native EA: 0x46ef3a1736f0 (j2cc_a_hJ_l_5)
    private native mz l(Object[] var1);

    @Nullable
    // native EA: 0x46ef3a17fc20 (j2cc_a_hJ_f_6)
    public native oD f(cC var1);

    public void x(cC param1, J param2, Dw param3) {
        CEs cEs;
        int n;
        int n2;
        int n3;
        long l;
        block27: {
            Backtrack hJ2;
            CallSite callSite;
            block25: {
                block26: {
                    block23: {
                        block24: {
                            block22: {
                                block20: {
                                    block21: {
                                        l = a ^ 0x7FFE102F403FL;
                                        long l2 = l ^ 0x69FB4879DFC3L;
                                        n3 = (int)(l2 >>> 48);
                                        n2 = (int)(l2 << 16 >>> 48);
                                        n = (int)(l2 << 32 >>> 32);
                                        callSite = Backtrack.c("\u00ef", (long)-5046502647412503194L, (long)l);
                                        try {
                                            try {
                                                hJ2 = this;
                                                if (callSite == false) break block20;
                                                if (Backtrack.c("\u00d4", (Object)((Object)hJ2), (long)-5047063006433266102L, (long)l) != false) break block21;
                                                return;
                                            }
                                            catch (Pl pl) {
                                                throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                                            }
                                        }
                                        catch (Pl pl) {
                                            throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                                        }
                                    }
                                    hJ2 = this;
                                }
                                try {
                                    try {
                                        if (callSite == false) break block22;
                                        if (hJ2.z == null) return;
                                    }
                                    catch (Pl pl) {
                                        throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                                    }
                                    hJ2 = this;
                                }
                                catch (Pl pl) {
                                    throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                                }
                            }
                            try {
                                try {
                                    if (callSite == false) break block23;
                                    if (hJ2.G != null) break block24;
                                    return;
                                }
                                catch (Pl pl) {
                                    throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                                }
                            }
                            catch (Pl pl) {
                                throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                            }
                        }
                        hJ2 = this;
                    }
                    try {
                        try {
                            if (callSite == false) break block25;
                            if (Backtrack.c("\u00d4", (Object)hJ2.M, (long)-5045169385665845375L, (long)l) != false) break block26;
                            return;
                        }
                        catch (Pl pl) {
                            throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                        }
                    }
                    catch (Pl pl) {
                        throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                    }
                }
                hJ2 = this;
            }
            CEs cEs2 = hJ2.z;
            try {
                try {
                    cEs = cEs2;
                    if (callSite == false) break block27;
                    if (!(cEs instanceof CEs)) return;
                }
                catch (Pl pl) {
                    throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
                }
                cEs = cEs2;
            }
            catch (Pl pl) {
                throw Backtrack.c("\u00ef", (Object)((Object)pl), (long)-5047843778256714179L, (long)l);
            }
        }
        CEs cEs3 = cEs;
        Backtrack.c("\u00d4", (Object)dw, () -> this.lambda$submit$0(j, (char)n3, (short)n2, cEs3, n), (long)-5044053089442894479L, (long)l);
    }

    @EventHandler
    // native EA: 0x46ef3a181700 (j2cc_a_hJ_R_8)
    public native void R(JL var1);

    @EventHandler
    // native EA: 0x46ef3a189850 (j2cc_a_hJ_Q_9)
    public native void Q(Y5 var1);

    // native EA: 0x46ef3a195290 (j2cc_a_hJ_H_10)
    private native CEs H(Object[] var1);

    // native EA: 0x46ef3a197e70 (j2cc_a_hJ_s_11)
    public native boolean s();

    // native EA: 0x46ef3a19c2f0 (j2cc_a_hJ_B_12)
    private native void B(Object[] var1);

    // native EA: 0x46ef3a1a5f70 (j2cc_a_hJ_e_13)
    private native void e(Object[] var1);

    // native EA: 0x46ef3a1a9940 (j2cc_a_hJ_A_14)
    private native int A(long var1, mZ var3);

    // native EA: 0x46ef3a1adf50 (j2cc_a_hJ_D_15)
    private native void D(Object[] var1);

    // native EA: 0x46ef3a1b47c0 (j2cc_a_hJ_v_16)
    private native boolean v(Object[] var1);

    // native EA: 0x46ef3a1c8660 (j2cc_a_hJ_R_17)
    private native boolean R(Object[] var1);

    // native EA: 0x46ef3a1cb6f0 (j2cc_a_hJ_Z_18)
    private native boolean Z(Object[] var1);

    @EventHandler
    // native EA: 0x46ef3a1d0130 (j2cc_a_hJ_B_19)
    public native void B(Yn var1);

    // native EA: 0x46ef3a1d8380 (j2cc_a_hJ_u_20)
    private native void u(Object[] var1);

    // native EA: 0x46ef3a1dbc20 (j2cc_a_hJ_N_21)
    private native void N(Object[] var1);

    // native EA: 0x46ef3a1ddc10 (j2cc_a_hJ_l_22)
    public native bJ l();

    // native EA: 0x46ef3a1ddd10 (j2cc_a_hJ_m_23)
    public native bJ m();

    // native EA: 0x46ef3a1dde10 (j2cc_a_hJ_e_24)
    public native bJ e();

    // native EA: 0x46ef3a1ddf10 (j2cc_a_hJ_N_25)
    public native bN N();

    // native EA: 0x46ef3a1de010 (j2cc_a_hJ_e_26)
    public native AQ e();

    // native EA: 0x46ef3a1de110 (j2cc_a_hJ_L_27)
    public native bN L();

    // native EA: 0x46ef3a1de210 (j2cc_a_hJ_C_28)
    public bN C() {
    return this.lastAttackTime;
    }

    // native EA: 0x46ef3a1de310 (j2cc_a_hJ_R_29)
    public native bN R();

    // native EA: 0x46ef3a1de410 (j2cc_a_hJ_P_30)
    public bZ P() {
    return this.targetMode;
    }

    // native EA: 0x46ef3a1de510 (j2cc_a_hJ_g_31)
    public ri g() {
    return this.hit;
    }

    // native EA: 0x46ef3a1de610 (j2cc_a_hJ_T_32)
    public ri T() {
    return this.distance;
    }

    // native EA: 0x46ef3a207cf0 (j2cc_a_hJ_E_33)
    public AQ E() {
    return this.delayKnockback;
    }

    // native EA: 0x46ef3a1de710 (j2cc_a_hJ_o_34)
    public bJ o() {
    return this.knockDelay;
    }

    // native EA: 0x46ef3a1de810 (j2cc_a_hJ_A_35)
    public native PW A();

    // native EA: 0x46ef3a1de910 (j2cc_a_hJ_B_36)
    public native aZ B();

    // native EA: 0x46ef3a1dea10 (j2cc_a_hJ_R_37)
    public native aZ R();

    // native EA: 0x46ef3a1deb10 (j2cc_a_hJ_m_38)
    public native aZ m();

    // native EA: 0x46ef3a1dec10 (j2cc_a_hJ_p_39)
    public nI p() {
    return this.l;
    }

    // native EA: 0x46ef3a1ded10 (j2cc_a_hJ_j_40)
    public CEs j() {
    return this.z;
    }

    // native EA: 0x46ef3a1dee10 (j2cc_a_hJ_y_41)
    public mz y() {
    return this.f;
    }

    // native EA: 0x46ef3a1def10 (j2cc_a_hJ_L_42)
    public native mz L();

    // native EA: 0x46ef3a1df010 (j2cc_a_hJ_F_43)
    public int F() {
    return this.q;
    }

    // native EA: 0x46ef3a1df110 (j2cc_a_hJ_D_44)
    public native int D();

    // native EA: 0x46ef3a1df210 (j2cc_a_hJ_A_45)
    public native dp A();

}