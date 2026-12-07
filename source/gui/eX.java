/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/eX
 * Role           : GUI layout rectangle / anchor model
 * Confidence     : medium-high
 *
 * Immutable width/height pair with the arithmetic helpers used by the screen
 * layout engine (scale, add, subtract, dot, clamp, min/max variants).
 */

package a;

import java.util.Objects;

public class eX {

    /** Zero size. */
    public static final eX a = new eX(0.0f, 0.0f);
    /** 1x1 size. */
    public static final eX H = new eX(1.0f, 1.0f);
    /** Full-HD design size. */
    public static final eX i = new eX(1920.0f, 1080.0f);
    /** Square unit used for scaling. */
    public static final eX P = new eX(1.0f, 1.0f);
    /** Common layout sizes. */
    public static final eX U = new eX(16.0f, 16.0f);
    public static final eX X = new eX(0.5f, 0.5f);
    public static final eX J = new eX(2.0f, 2.0f);
    public static final eX j = new eX(4.0f, 4.0f);

    /** Width. */
    public final float R;

    /** Height. */
    public final float b;

    public eX(float f, float f2) {
        this.R = f;
        this.b = f2;
    }

    /** Uniform scale. */
    public eX j(float f) {
        return new eX(this.R * f, this.b * f);
    }

    /** Dot product. */
    public float M(eX eX2) {
        return this.R * eX2.R + this.b * eX2.b;
    }

    /** Component-wise addition. */
    public eX z(eX eX2) {
        return new eX(this.R + eX2.R, this.b + eX2.b);
    }

    /** Adds a uniform inset. */
    public eX B(float f) {
        return new eX(this.R + f, this.b + f);
    }

    /** Clamps both components to at least 0. */
    public eX u() {
        return new eX(Math.max(0.0f, this.R), Math.max(0.0f, this.b));
    }

    /** Largest component. */
    public float l() {
        return Math.max(this.R, this.b);
    }

    /** Smallest component. */
    public float t() {
        return Math.min(this.R, this.b);
    }

    /** Component-wise subtraction. */
    public float C(eX eX2) {
        return this.R - eX2.R + (this.b - eX2.b);
    }

    /** Component-wise minimum. */
    public eX E() {
        return new eX(Math.min(this.R, this.b), Math.min(this.R, this.b));
    }

    /** Uniform scale by a double. */
    public eX P(double d) {
        return new eX((float)((double)this.R * d), (float)((double)this.b * d));
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof eX other)) {
            return false;
        }
        return Float.compare(this.R, other.R) == 0 && Float.compare(this.b, other.b) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.R, this.b);
    }
}
