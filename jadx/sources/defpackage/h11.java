package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h11 implements v3c {
    public final s2b a;
    public final float b;

    public h11(s2b s2bVar, float f) {
        this.a = s2bVar;
        this.b = f;
    }

    @Override // defpackage.v3c
    public final long a() {
        int i = qv2.k;
        return qv2.j;
    }

    @Override // defpackage.v3c
    public final f11 b() {
        return this.a;
    }

    @Override // defpackage.v3c
    public final float c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h11)) {
            return false;
        }
        h11 h11Var = (h11) obj;
        return this.a.equals(h11Var.a) && Float.compare(this.b, h11Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.a);
        sb.append(", alpha=");
        return ksb.q(sb, this.b, ')');
    }
}
