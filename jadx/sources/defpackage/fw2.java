package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fw2 implements v3c {
    public final long a;

    public fw2(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        p86.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.v3c
    public final long a() {
        return this.a;
    }

    @Override // defpackage.v3c
    public final f11 b() {
        return null;
    }

    @Override // defpackage.v3c
    public final float c() {
        return qv2.d(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fw2)) {
            return false;
        }
        long j = ((fw2) obj).a;
        int i = qv2.k;
        return ngc.a(this.a, j);
    }

    public final int hashCode() {
        int i = qv2.k;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) qv2.i(this.a)) + ')';
    }
}
