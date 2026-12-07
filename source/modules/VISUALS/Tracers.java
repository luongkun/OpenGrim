/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Tracers (id 79)
 * Category: VISUALS
 * Original class: a.Uu
 * Description: Draws lines toward selected entities
 *
 * Recovered surface: 9 field(s), 3 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class Tracers extends xC implements F5 {
    private final AB boolSetting;
    private final bN sliderSetting;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final ri modeEntry3;
    private final ri modeEntry4;

    public Tracers() {
        // Module descriptor and settings.
        super(eu.B("Tracers", false, zO.Z));
        this.boolSetting = new AB(this).U(true);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(1.0).B(3.0).F(1.0);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).w(Kf.I);
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeEntry = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry2 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry3 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry4 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.A) {
                return oD.R;
            }
        } catch (Pl var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC param1, J param2, Dw param3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         *
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 13[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

}