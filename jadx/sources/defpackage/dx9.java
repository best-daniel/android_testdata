package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dx9 implements n76 {
    public final boolean a;
    public final float b;
    public final long c;

    public dx9(float f, long j, boolean z) {
        this.a = z;
        this.b = f;
        this.c = j;
    }

    @Override // defpackage.n76
    public final r14 a(r58 r58Var) {
        return new h24(r58Var, this.a, this.b, new g24(this, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx9)) {
            return false;
        }
        dx9 dx9Var = (dx9) obj;
        if (this.a != dx9Var.a || !ja4.b(this.b, dx9Var.b)) {
            return false;
        }
        long j = dx9Var.c;
        int i = qv2.k;
        return ngc.a(this.c, j);
    }

    @Override // defpackage.n76
    public final int hashCode() {
        int iF = ksb.f(Boolean.hashCode(this.a) * 31, this.b, 961);
        int i = qv2.k;
        return Long.hashCode(this.c) + iF;
    }
}
