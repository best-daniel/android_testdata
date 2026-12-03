package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class im3 {
    public final ei9 a;
    public final boolean b;

    public im3(ei9 ei9Var, boolean z) {
        this.a = ei9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof im3) {
            im3 im3Var = (im3) obj;
            if (im3Var.a.equals(this.a) && im3Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }
}
