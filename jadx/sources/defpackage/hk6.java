package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hk6 {
    public final String a;
    public final f25 b;
    public final float c;
    public final float d;
    public final float e;

    public hk6(String str, f25 f25Var, float f, float f2, float f3) {
        str.getClass();
        this.a = str;
        this.b = f25Var;
        this.c = f;
        this.d = f2;
        this.e = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hk6)) {
            return false;
        }
        hk6 hk6Var = (hk6) obj;
        return rg6.d(this.a, hk6Var.a) && this.b.equals(hk6Var.b) && Float.compare(this.c, hk6Var.c) == 0 && Float.compare(this.d, hk6Var.d) == 0 && Float.compare(this.e, hk6Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + ksb.f(ksb.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JaumPropPose(id=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", rotation=");
        ksb.t(sb, this.c, ", scale=", this.d, ", opacity=");
        return px3.k(sb, this.e, ")");
    }
}
