package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gq9 extends b1f {
    public final b1f e;
    public final int f;

    public gq9(b1f b1fVar, int i) {
        this.e = b1fVar;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gq9)) {
            return false;
        }
        gq9 gq9Var = (gq9) obj;
        return gq9Var.e.equals(this.e) && gq9Var.f == this.f;
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.f * 31);
    }
}
