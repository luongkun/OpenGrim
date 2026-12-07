/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/yg
 * Role           : screen construction context (record)
 * Confidence     : high
 *
 * Bundles everything a yN subclass needs at construction time: the render
 * host, draw context, title node, caller-supplied model and scene container.
 * {@link #y(gF, Fv, String, Function)} is the standard factory used by the
 * module screens.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names are preserved.
 */

package a;

import java.util.function.Function;

public record yg<M>(gF EU, Pe sL, IF kP, M ae, O VX) {

    /** Builds a context plus its title node and scene for a new screen. */
    public static <M> yg<M> y(gF host, Fv context, String title, Function<Pe, M> modelFactory) {
        Pe draw = host.h().e(ka.k);

        IF titleNode = new IF();
        titleNode.V(i2.U("w-grow h-grow"));

        M model = modelFactory.apply(draw);
        return new yg<M>(host, draw, titleNode, model, context.t(draw, title, titleNode, model));
    }

    /** Scene wrapper for the title node. */
    public cJ v() {
        return new cJ(this.kP);
    }
}
