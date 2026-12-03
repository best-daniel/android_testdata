package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b39 {
    public static final b39 d = new b39(1.0f, 1.0f);
    public final float a;
    public final float b;
    public final int c;

    static {
        mmc.C(0);
        mmc.C(1);
    }

    public b39(float f, float f2) {
        crf.f(f > 0.0f);
        crf.f(f2 > 0.0f);
        this.a = f;
        this.b = f2;
        this.c = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b39.class == obj.getClass()) {
            b39 b39Var = (b39) obj;
            if (this.a == b39Var.a && this.b == b39Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.a), Float.valueOf(this.b)};
        String str = mmc.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
