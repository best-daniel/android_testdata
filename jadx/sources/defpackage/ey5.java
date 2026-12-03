package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ey5 {
    public final long a;
    public final String b;
    public final xu5 c;
    public final ArrayList d;
    public final boolean e;
    public final mx5 f;

    public ey5(long j, String str, xu5 xu5Var, ArrayList arrayList, boolean z, mx5 mx5Var) {
        this.a = j;
        this.b = str;
        this.c = xu5Var;
        this.d = arrayList;
        this.e = z;
        this.f = mx5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey5)) {
            return false;
        }
        ey5 ey5Var = (ey5) obj;
        return this.a == ey5Var.a && this.b.equals(ey5Var.b) && this.c == ey5Var.c && this.d.equals(ey5Var.d) && this.e == ey5Var.e && rg6.d(this.f, ey5Var.f);
    }

    public final int hashCode() {
        int i = ksb.i(px3.e(this.d, (this.c.hashCode() + ksb.h(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31), 31, this.e);
        mx5 mx5Var = this.f;
        return i + (mx5Var == null ? 0 : mx5Var.hashCode());
    }

    public final String toString() {
        return "HtmlArtifactStateRead(seq=" + this.a + ", version=" + this.b + ", role=" + this.c + ", changes=" + this.d + ", agent=" + this.e + ", screenValues=" + this.f + ")";
    }
}
