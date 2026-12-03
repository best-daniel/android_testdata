package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class im2 implements sm2 {
    public final w02 a;
    public final qu1 b;
    public final mh2 c;

    public im2(w02 w02Var, qu1 qu1Var, mh2 mh2Var) {
        this.a = w02Var;
        this.b = qu1Var;
        this.c = mh2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof im2)) {
            return false;
        }
        im2 im2Var = (im2) obj;
        return this.a.equals(im2Var.a) && this.b.equals(im2Var.b) && rg6.d(this.c, im2Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        mh2 mh2Var = this.c;
        return iHashCode + (mh2Var == null ? 0 : mh2Var.hashCode());
    }

    public final String toString() {
        return "AssistantPhotos(entry=" + this.a + ", column=" + this.b + ", reply=" + this.c + ")";
    }
}
