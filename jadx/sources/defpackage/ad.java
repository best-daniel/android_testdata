package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ad extends to3 {
    public final v81 a;

    public ad(v81 v81Var) {
        this.a = v81Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ad) {
            return this.a == ((ad) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return "AddCallResult(SuccessCallSessionLegacy)";
    }
}
