package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gye {
    public final List a;

    public gye(b66 b66Var) {
        if (b66Var != null) {
            this.a = b66Var;
        } else {
            s16.u("Null autocompletePredictions");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gye) {
            return this.a.equals(((gye) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String string = this.a.toString();
        return hh3.j(new StringBuilder(string.length() + 61), "FindAutocompletePredictionsResponse{autocompletePredictions=", string, '}');
    }
}
