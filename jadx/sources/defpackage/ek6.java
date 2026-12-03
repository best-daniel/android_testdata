package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ek6 {
    public final f25 a;
    public final float b;
    public final float c;
    public final h25 d;
    public final float e;

    public ek6(f25 f25Var, float f, float f2, h25 h25Var, float f3) {
        this.a = f25Var;
        this.b = f;
        this.c = f2;
        this.d = h25Var;
        this.e = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ek6)) {
            return false;
        }
        ek6 ek6Var = (ek6) obj;
        return this.a.equals(ek6Var.a) && Float.compare(this.b, ek6Var.b) == 0 && Float.compare(this.c, ek6Var.c) == 0 && this.d.equals(ek6Var.d) && Float.compare(this.e, ek6Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + ((this.d.hashCode() + ksb.f(ksb.f(this.a.hashCode() * 31, this.b, 31), this.c, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Light(at=");
        sb.append(this.a);
        sb.append(", depth=");
        sb.append(this.b);
        sb.append(", radius=");
        sb.append(this.c);
        sb.append(", color=");
        sb.append(this.d);
        sb.append(", white=");
        return px3.k(sb, this.e, ")");
    }
}
