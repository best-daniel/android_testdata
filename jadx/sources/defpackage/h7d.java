package defpackage;

import com.google.android.gms.common.Feature;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h7d {
    public final rv a;
    public final Feature b;

    public /* synthetic */ h7d(rv rvVar, Feature feature) {
        this.a = rvVar;
        this.b = feature;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h7d)) {
            return false;
        }
        h7d h7dVar = (h7d) obj;
        return lmf.a(this.a, h7dVar.a) && lmf.a(this.b, h7dVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        u66 u66Var = new u66(this);
        u66Var.a(this.a, "key");
        u66Var.a(this.b, "feature");
        return u66Var.toString();
    }
}
